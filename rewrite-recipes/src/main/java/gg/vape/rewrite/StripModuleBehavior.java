package gg.vape.rewrite;

import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.TreeVisitor;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.tree.Expression;
import org.openrewrite.java.tree.J;
import org.openrewrite.java.tree.Statement;
import org.openrewrite.java.tree.TypeUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StripModuleBehavior extends Recipe {
    private static final String MOD_TYPE = "gg.vape.module.Mod";
    private static final String VALUE_TYPE = "gg.vape.value.Value";

    @Override
    public String getDisplayName() {
        return "Strip module behavior while retaining settings";
    }

    @Override
    public String getDescription() {
        return "Keep module settings and their initialization/registration, and remove operational fields and methods.";
    }

    @Override
    public TreeVisitor<?, ExecutionContext> getVisitor() {
        return new JavaIsoVisitor<ExecutionContext>() {
            @Override
            public J.CompilationUnit visitCompilationUnit(J.CompilationUnit compilationUnit, ExecutionContext ctx) {
                String sourcePath = compilationUnit.getSourcePath().toString().replace('\\', '/');
                if (!sourcePath.matches("(^|.*/)src/main/java/gg/vape/module/.+\\.java")) {
                    return compilationUnit;
                }
                return super.visitCompilationUnit(compilationUnit, ctx);
            }

            @Override
            public J.ClassDeclaration visitClassDeclaration(J.ClassDeclaration classDeclaration,
                    ExecutionContext ctx) {
                J.ClassDeclaration cd = super.visitClassDeclaration(classDeclaration, ctx);
                if (cd.getExtends() == null
                        || (!TypeUtils.isOfClassType(cd.getExtends().getType(), MOD_TYPE)
                        && !extendsImportedMod(cd))) {
                    return cd;
                }

                J.MethodDeclaration noArgConstructor = findNoArgConstructor(cd);
                if (noArgConstructor == null || noArgConstructor.getBody() == null) {
                    return cd;
                }

                Map<String, J.VariableDeclarations> fields = new HashMap<>();
                Set<String> retainedFields = new HashSet<>();
                for (Statement member : cd.getBody().getStatements()) {
                    if (!(member instanceof J.VariableDeclarations)) {
                        continue;
                    }
                    J.VariableDeclarations field = (J.VariableDeclarations) member;
                    for (J.VariableDeclarations.NamedVariable variable : field.getVariables()) {
                        String name = variable.getName().getSimpleName();
                        fields.put(name, field);
                        if (field.getTypeExpression() != null
                                && TypeUtils.isAssignableTo(VALUE_TYPE, field.getTypeExpression().getType())) {
                            retainedFields.add(name);
                        }
                    }
                }

                List<Statement> constructorStatements = noArgConstructor.getBody().getStatements();
                retainSettingDependencies(fields, retainedFields, constructorStatements);

                List<Statement> retainedConstructorStatements = new ArrayList<>();
                for (Statement statement : constructorStatements) {
                    if (isSuperCall(statement)
                            || containsSettingInitialization(statement, retainedFields)) {
                        retainedConstructorStatements.add(statement);
                    }
                }

                List<Statement> retainedMembers = new ArrayList<>();
                for (Statement member : cd.getBody().getStatements()) {
                    if (member instanceof J.VariableDeclarations) {
                        J.VariableDeclarations field = (J.VariableDeclarations) member;
                        boolean keep = false;
                        for (J.VariableDeclarations.NamedVariable variable : field.getVariables()) {
                            if (retainedFields.contains(variable.getName().getSimpleName())) {
                                keep = true;
                                break;
                            }
                        }
                        if (keep) {
                            retainedMembers.add(member);
                        }
                    } else if (member instanceof J.MethodDeclaration) {
                        J.MethodDeclaration method = (J.MethodDeclaration) member;
                        if (method.getReturnTypeExpression() == null
                                && method.getName().getSimpleName().equals(cd.getSimpleName())
                                && hasNoParameters(method)) {
                            retainedMembers.add(method.withBody(
                                    method.getBody().withStatements(retainedConstructorStatements)));
                        }
                    }
                }

                J.ClassDeclaration stripped = cd.withBody(cd.getBody().withStatements(retainedMembers));
                if (stripped.getImplements() != null && !stripped.getImplements().isEmpty()) {
                    stripped = stripped.withImplements(Collections.emptyList());
                }
                return stripped;
            }

            private boolean extendsImportedMod(J.ClassDeclaration classDeclaration) {
                if (!(classDeclaration.getExtends() instanceof J.Identifier)
                        || !((J.Identifier) classDeclaration.getExtends()).getSimpleName().equals("Mod")) {
                    return false;
                }
                J.CompilationUnit compilationUnit = getCursor().firstEnclosingOrThrow(J.CompilationUnit.class);
                return compilationUnit.getImports().stream()
                        .anyMatch(imported -> imported.getQualid().printTrimmed(getCursor()).equals(MOD_TYPE));
            }
        };
    }

    private static boolean hasNoParameters(J.MethodDeclaration method) {
        return method.getParameters().isEmpty()
                || (method.getParameters().size() == 1 && method.getParameters().get(0) instanceof J.Empty);
    }

    private static J.MethodDeclaration findNoArgConstructor(J.ClassDeclaration classDeclaration) {
        for (Statement member : classDeclaration.getBody().getStatements()) {
            if (!(member instanceof J.MethodDeclaration)) {
                continue;
            }
            J.MethodDeclaration method = (J.MethodDeclaration) member;
            if (method.getReturnTypeExpression() == null
                    && method.getName().getSimpleName().equals(classDeclaration.getSimpleName())
                    && hasNoParameters(method)) {
                return method;
            }
        }
        return null;
    }

    private static void retainSettingDependencies(Map<String, J.VariableDeclarations> fields,
            Set<String> retainedFields, List<Statement> constructorStatements) {
        boolean changed;
        do {
            Set<String> references = new HashSet<>();
            for (String retained : retainedFields) {
                J.VariableDeclarations field = fields.get(retained);
                if (field != null) {
                    collectFieldInitializerReferences(field, retained, references);
                }
            }
            for (Statement statement : constructorStatements) {
                String assignedField = assignedFieldName(statement);
                if (assignedField != null && retainedFields.contains(assignedField)) {
                    collectReferences(statement, references);
                } else if (isSuperCall(statement)) {
                    collectReferences(statement, references);
                }
            }
            references.retainAll(fields.keySet());
            changed = retainedFields.addAll(references);
        } while (changed);
    }

    private static void collectFieldInitializerReferences(J.VariableDeclarations field,
            String fieldName, Set<String> references) {
        for (J.VariableDeclarations.NamedVariable variable : field.getVariables()) {
            if (!variable.getName().getSimpleName().equals(fieldName) || variable.getInitializer() == null) {
                continue;
            }
            collectReferences(variable.getInitializer(), references);
        }
    }

    private static String assignedFieldName(Statement statement) {
        if (!(statement instanceof J.Assignment)) {
            return null;
        }
        Expression variable = ((J.Assignment) statement).getVariable();
        if (variable instanceof J.Identifier) {
            return ((J.Identifier) variable).getSimpleName();
        }
        if (variable instanceof J.FieldAccess) {
            return ((J.FieldAccess) variable).getName().getSimpleName();
        }
        return null;
    }

    private static boolean isSuperCall(Statement statement) {
        return statement instanceof J.MethodInvocation
                && ((J.MethodInvocation) statement).getName().getSimpleName().equals("super");
    }

    private static boolean containsSettingInitialization(Statement statement, Set<String> retainedFields) {
        if (isSuperCall(statement)) {
            return true;
        }
        String assignedField = assignedFieldName(statement);
        if (assignedField != null && retainedFields.contains(assignedField)) {
            return true;
        }

        boolean[] found = {false};
        new JavaIsoVisitor<boolean[]>() {
            @Override
            public J.MethodInvocation visitMethodInvocation(J.MethodInvocation method, boolean[] state) {
                Expression select = method.getSelect();
                if (method.getSimpleName().equals("addValue")
                        || (select != null && retainedFields.contains(selectedFieldName(select)))) {
                    state[0] = true;
                }
                return super.visitMethodInvocation(method, state);
            }

            @Override
            public J.Assignment visitAssignment(J.Assignment assignment, boolean[] state) {
                String fieldName = assignedFieldName(assignment);
                if (fieldName != null && retainedFields.contains(fieldName)) {
                    state[0] = true;
                }
                return super.visitAssignment(assignment, state);
            }
        }.visit(statement, found);
        return found[0];
    }

    private static String selectedFieldName(Expression select) {
        if (select instanceof J.Identifier) {
            return ((J.Identifier) select).getSimpleName();
        }
        if (select instanceof J.FieldAccess) {
            return ((J.FieldAccess) select).getName().getSimpleName();
        }
        return "";
    }

    private static void collectReferences(org.openrewrite.Tree tree, Set<String> references) {
        new JavaIsoVisitor<Set<String>>() {
            @Override
            public J.Identifier visitIdentifier(J.Identifier identifier, Set<String> names) {
                names.add(identifier.getSimpleName());
                return super.visitIdentifier(identifier, names);
            }
        }.visit(tree, references);
    }
}

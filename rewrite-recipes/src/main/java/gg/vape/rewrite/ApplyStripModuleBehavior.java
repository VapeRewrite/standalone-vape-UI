package gg.vape.rewrite;

import org.openrewrite.InMemoryExecutionContext;
import org.openrewrite.RecipeRun;
import org.openrewrite.Result;
import org.openrewrite.SourceFile;
import org.openrewrite.internal.InMemoryLargeSourceSet;
import org.openrewrite.java.JavaParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public final class ApplyStripModuleBehavior {
    private ApplyStripModuleBehavior() {
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 1 || args.length > 2) {
            throw new IllegalArgumentException("Expected repository root and optional --dry-run");
        }

        Path repositoryRoot = Path.of(args[0]).toAbsolutePath().normalize();
        boolean dryRun = args.length == 2 && args[1].equals("--dry-run");
        if (args.length == 2 && !dryRun) {
            throw new IllegalArgumentException("Unknown option: " + args[1]);
        }
        Path sourceRoot = repositoryRoot.resolve("src/main/java");
        if (!Files.isDirectory(sourceRoot)) {
            throw new IllegalArgumentException("Source directory not found: " + sourceRoot);
        }

        List<Path> javaFiles;
        try (Stream<Path> paths = Files.walk(sourceRoot)) {
            javaFiles = paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".java"))
                    .toList();
        }

        List<Throwable> errors = new ArrayList<>();
        InMemoryExecutionContext context = new InMemoryExecutionContext(errors::add);
        List<SourceFile> sources = JavaParser.fromJavaVersion()
                .build()
                .parse(javaFiles, repositoryRoot, context)
                .toList();
        RecipeRun recipeRun = new StripModuleBehavior().run(new InMemoryLargeSourceSet(sources), context);
        if (!errors.isEmpty()) {
            throw new IllegalStateException("OpenRewrite reported " + errors.size() + " error(s)", errors.get(0));
        }

        List<Result> results = recipeRun.getChangeset().getAllResults();
        for (Result result : results) {
            Path output = repositoryRoot.resolve(result.getAfter().getSourcePath());
            System.out.println((dryRun ? "Would update " : "Updating ") + output);
            if (!dryRun) {
                Files.writeString(output, result.getAfter().printAll());
            }
        }
        System.out.println((dryRun ? "Would update " : "Updated ") + results.size()
                + " file(s) from " + sources.size() + " Java source(s).");
    }
}

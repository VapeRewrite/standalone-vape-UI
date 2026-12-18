package gg.vape.rewrite;

import org.junit.jupiter.api.Test;
import org.openrewrite.java.JavaParser;
import org.openrewrite.test.RewriteTest;
import org.openrewrite.test.RecipeSpec;

import static org.openrewrite.java.Assertions.java;

class StripModuleBehaviorTest implements RewriteTest {
    @Override
    public void defaults(RecipeSpec spec) {
        spec.recipe(new StripModuleBehavior())
                .parser(JavaParser.fromJavaVersion().dependsOn(
                        "package gg.vape.module; public class Mod { public Mod(String name) {} public void addValue(Object... values) {} }",
                        "package gg.vape.value; public class Value { public static Value create(Object owner) { return new Value(); } }",
                        "package gg.vape.module.support; public class Choice { public Choice() {} }"
                ));
    }

    @Test
    void keepsSettingsAndTheirRegistrationButRemovesBehavior() {
        rewriteRun(
                java(
                        """
                          package gg.vape.module.combat;

                          import gg.vape.module.Mod;
                          import gg.vape.module.support.Choice;
                          import gg.vape.value.Value;

                          class SampleModule extends Mod {
                              private final Value setting;
                              private final Choice choice;
                              private int runtimeState;

                              SampleModule() {
                                  super("Sample");
                                  this.choice = new Choice();
                                  this.setting = Value.create(this.choice);
                                  this.addValue(this.setting);
                                  this.runtimeState = 1;
                              }

                              void update() {
                                  runtimeState++;
                              }
                          }
                          """,
                        """
                          package gg.vape.module.combat;

                          import gg.vape.module.Mod;
                          import gg.vape.module.support.Choice;
                          import gg.vape.value.Value;

                          class SampleModule extends Mod {
                              private final Value setting;
                              private final Choice choice;

                              SampleModule() {
                                  super("Sample");
                                  this.choice = new Choice();
                                  this.setting = Value.create(this.choice);
                                  this.addValue(this.setting);
                              }
                          }
                          """,
                        spec -> spec.path("src/main/java/gg/vape/module/combat/SampleModule.java")
                )
        );
    }

    @Test
    void ignoresNonModuleTypesAndFilesOutsideModuleSourcePath() {
        rewriteRun(
                java(
                        """
                          package gg.vape.module.control;

                          class ControlHelper {
                              private int state;
                              void update() {
                                  state++;
                              }
                          }
                          """
                ),
                java(
                        """
                          package elsewhere;

                          import gg.vape.module.Mod;

                          class OtherModule extends Mod {
                              OtherModule() {
                                  super("Other");
                              }

                              void update() {
                              }
                          }
                          """,
                        spec -> spec.path("src/main/java/elsewhere/OtherModule.java")
                )
        );
    }
}

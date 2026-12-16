package gg.vape.ui.click.frame.impl.main;

public enum ClickGuiSection {
    MODULES("Modules"),
    FRIENDS("Friends"),
    PROFILES("Profiles"),
    MACROS("Macros");

    private static final /* synthetic */ ClickGuiSection[] R;
    private final String displayName;

    static {
        String[] stringArray = new String[]{"FRIENDS", "PROFILES", "Profiles", "Modules", "Friends", "MODULES"};



        R = new ClickGuiSection[]{MODULES, FRIENDS, PROFILES, MACROS};
    }

    public String A() {
        return this.displayName;
    }

    private ClickGuiSection(String string2) {
        this.displayName = string2;
    }
}


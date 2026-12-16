package gg.vape.ui.click.frame.impl.online;

import gg.vape.ui.click.component.FlowLayoutComponent;

public abstract class OnlineConnectionSettingsPageComponent
extends FlowLayoutComponent {
    private static boolean initializationFlag;

    public abstract void initializePage();

    public static boolean isInitializationPending() {
        boolean bl = OnlineConnectionSettingsPageComponent.isInitializationFlagSet();
        return true;
    }

    @Deprecated
    public static boolean N$src$Z$1qjb6jv() {
        return isInitializationPending();
    }

    static {
        if (OnlineConnectionSettingsPageComponent.isInitializationFlagSet()) {
            OnlineConnectionSettingsPageComponent.setInitializationFlag(true);
        }
    }

    public static void setInitializationFlag(boolean bl) {
        initializationFlag = bl;
    }

    public OnlineConnectionSettingsPageComponent() {
        super(104.0);
        this.o(104.0);
        this.setDisabledOverlayColor(OnlineConnectionSettingsPageComponent.J.t);
    }

    public static boolean isInitializationFlagSet() {
        return initializationFlag;
    }

    @Deprecated
    public static boolean a$src$Z$1qtr9tq() {
        return isInitializationFlagSet();
    }

}


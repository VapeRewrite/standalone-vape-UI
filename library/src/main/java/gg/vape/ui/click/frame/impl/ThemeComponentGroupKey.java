package gg.vape.ui.click.frame.impl;

import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public final class ThemeComponentGroupKey {
    @Nullable
    private final String iconKey;
    private final String groupName;

    @Nullable
    public String getIconKey() {
        return this.iconKey;
    }

    @Deprecated
    public String u() {
        return this.getIconKey();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ThemeComponentGroupKey other = (ThemeComponentGroupKey)object;
        return Objects.equals(this.groupName, other.groupName)
                && Objects.equals(this.iconKey, other.iconKey);
    }

    public int hashCode() {
        return Objects.hash(this.groupName, this.iconKey);
    }

    public String getGroupName() {
        return this.groupName;
    }

    @Deprecated
    public String h() {
        return this.getGroupName();
    }

    public ThemeComponentGroupKey(String groupName, @Nullable String iconKey) {
        this.groupName = groupName;
        this.iconKey = iconKey;
    }

}


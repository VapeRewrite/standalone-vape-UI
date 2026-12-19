package gg.vape.module.blatant;

import gg.vape.Vape;
import gg.vape.config.ClientSettings;
import gg.vape.event.EventHandler;
import gg.vape.mapping.MappedClasses;
import gg.vape.module.Category;
import gg.vape.module.MinecraftVersionConstraint;
import gg.vape.module.Mod;
import gg.vape.module.blatant.antibot.AntiBotBooleanValue;
import gg.vape.module.blatant.antibot.AntiBotEntityCache;
import gg.vape.module.blatant.antibot.AntiBotModeValue;
import gg.vape.module.blatant.antibot.AntiBotStateTracker;
import gg.vape.module.render.entity.RenderEntityContext;
import gg.vape.notification.NotificationType;
import gg.vape.unmap.ModeOption;
import gg.vape.utils.BlockUtil;
import gg.vape.utils.MathUtil;
import gg.vape.utils.MutableColor;
import gg.vape.utils.RotationUtil;
import gg.vape.value.BooleanValue;
import gg.vape.value.ModeValue;
import gg.vape.wrapper.impl.Block;
import gg.vape.wrapper.impl.BlockPos;
import gg.vape.wrapper.impl.BlockState;
import gg.vape.wrapper.impl.Entity;
import gg.vape.wrapper.impl.EntityLivingBase;
import gg.vape.wrapper.impl.EntityOtherPlayerMP;
import gg.vape.wrapper.impl.EntityPlayer;
import gg.vape.wrapper.impl.EntityPlayerSP;
import gg.vape.wrapper.impl.ForgeVersion;
import gg.vape.wrapper.impl.GameProfile;
import gg.vape.wrapper.impl.GuiPlayerTabOverlayBridge;
import gg.vape.wrapper.impl.Minecraft;
import gg.vape.wrapper.impl.NetHandlerPlayClientImpl;
import gg.vape.wrapper.impl.PlayerInfo;
import gg.vape.wrapper.impl.ScorePlayerTeam;
import gg.vape.wrapper.impl.Team;
import gg.vape.wrapper.impl.WorldClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import gg.vape.event.impl.EventEntityJoinWorld;
import gg.vape.event.impl.EventPrePlayerTick;
import gg.vape.event.impl.EventPreTick;

public class AntiBot
extends Mod {
    private final ModeValue teamColorMode;
    private final ModeOption darkBlueOption;
    private final ModeOption blueOption;
    private final ModeOption grayOption;
    private final BooleanValue recolorVisuals;
    private final ModeOption yellowOption;
    private final ModeOption greenOption;
    private final ModeOption darkPurpleOption;
    private final ModeOption darkAquaOption;
    private final ModeOption darkRedOption;
    private final BooleanValue antiBot;
    private final ModeOption redOption;
    private final BooleanValue autoDetectColor;
    private final ModeOption purpleOption;
    private final ModeOption goldOption;
    private final AntiBotBooleanValue detectedTeamColorValue;
    private final BooleanValue teamsByServer;
    private final ModeOption aquaOption;
    private final BooleanValue teamsByColor;
    private final ModeOption darkGrayOption;
    private final ModeOption darkGreenOption;
    private final ModeOption blackOption;
    private final ModeOption whiteOption;

    public AntiBot() {
        super("TargetFilter", -28416, Category.UTILITY, "");
        this.teamsByServer = BooleanValue.create(this, "Teams by server", false, "Ignore players on your team designated by the server\n\u00a7cThis is not guaranteed to be accurate, as server teams are assigned by the server");
        this.teamsByColor = BooleanValue.create(this, "Teams by color", false, "Ignore players with the selected name color\n\u00a7cThis is not guaranteed to be accurate - team colors depend on the server implementation");
        this.recolorVisuals = BooleanValue.create(this, "Recolor visuals", false, "Changes colors of visuals(Tracers, ESP) to their according team color");
        this.autoDetectColor = BooleanValue.create(this, "Auto-Detect color", true, "Automatically detects your team color\n\u00a7cThis is not guaranteed to be accurate, this relies on the server giving you the same name color as your teammates");
        this.antiBot = BooleanValue.create(this, "AntiBot", false, "Prevents modules from attacking bots");
        this.greenOption = new ModeOption("\u00a7aGreen", 0.8);
        this.darkGreenOption = new ModeOption("\u00a72Dark Green", 0.8);
        this.redOption = new ModeOption("\u00a7cRed", 0.8);
        this.darkRedOption = new ModeOption("\u00a74Dark Red", 0.8);
        this.yellowOption = new ModeOption("\u00a7eYellow", 0.8);
        this.goldOption = new ModeOption("\u00a76Gold", 0.8);
        this.blueOption = new ModeOption("\u00a79Blue", 0.8);
        this.darkBlueOption = new ModeOption("\u00a71Dark Blue", 0.8);
        this.aquaOption = new ModeOption("\u00a7bAqua", 0.8);
        this.darkAquaOption = new ModeOption("\u00a73Dark Aqua", 0.8);
        this.purpleOption = new ModeOption("\u00a7dPurple", 0.8);
        this.darkPurpleOption = new ModeOption("\u00a75Dark Purple", 0.8);
        this.grayOption = new ModeOption("\u00a77Gray", 0.8);
        this.darkGrayOption = new ModeOption("\u00a78Dark Gray", 0.8);
        this.whiteOption = new ModeOption("\u00a7fWhite", 0.8);
        this.blackOption = new ModeOption("\u00a70Black", 0.8);
        this.teamColorMode = AntiBotModeValue.create(this, "Your team color", "Uses this color to determine your team", this.greenOption, this.darkRedOption, this.redOption, this.goldOption, this.yellowOption, this.darkGreenOption, this.greenOption, this.aquaOption, this.darkAquaOption, this.darkBlueOption, this.blueOption, this.purpleOption, this.darkPurpleOption, this.whiteOption, this.grayOption, this.darkGrayOption, this.blackOption);
        this.detectedTeamColorValue = AntiBotBooleanValue.createWithDescription(this, "Your team color", "Shows your detected team color", null);
        if (ForgeVersion.MC_1_21_11.d()) {
            this.teamsByColor.addDependentValues(this.recolorVisuals, this.detectedTeamColorValue);
        } else {
            this.teamsByColor.addDependentValues(this.recolorVisuals, this.autoDetectColor, this.teamColorMode);
        }
        this.addValue(this.teamsByServer, this.teamsByColor, this.recolorVisuals);
    }

    public boolean isBot(Entity entity) { return false; }

    public boolean isTeammate(@Nullable EntityPlayerSP localPlayer, Entity entity) { return false; }

    public boolean isTeammate(Entity entity) { return false; }

    public MutableColor resolveEntityTeamColor(RenderEntityContext renderEntityContext, boolean bypassRecolorCheck, boolean allowDisabled) { return null; }
}

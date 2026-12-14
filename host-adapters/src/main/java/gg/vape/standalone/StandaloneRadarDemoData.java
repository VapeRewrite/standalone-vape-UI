package gg.vape.standalone;

import java.awt.Color;
import java.util.List;

public final class StandaloneRadarDemoData {
    private static final List<Player> PLAYERS = List.of(
            new Player(18.0, 10.0, null, true),
            new Player(-20.0, 22.0, null, false),
            new Player(8.0, -24.0, null, false));

    private StandaloneRadarDemoData() {
    }

    public static List<Player> getPlayers() {
        return PLAYERS;
    }

    public record Player(double relativeX, double relativeZ, Color teamColor, boolean attackable) {
    }
}

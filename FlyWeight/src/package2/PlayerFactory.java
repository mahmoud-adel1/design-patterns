package package2;

import java.util.HashMap;
import java.util.Map;

public class PlayerFactory {
    public static Map<String, Player> players = new HashMap<>();
    public static Player getPlayer(PlayerType playerType) {
        Player player = players.get(playerType.name());
        if (player == null) {
            switch (playerType) {
                case TERRORIST -> player = new Terrorist();
                case COUNTER_TERRORIST -> player = new CounterTerrorist();
                default -> throw new IllegalArgumentException("Type is not supported");
            }
            players.put(playerType.name(), player);
        }
        return player;
    }
}

package package2;

import java.util.Random;

public class Main {
    private static Random random = new Random();
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            PlayerType playerType = getRandomPlayerType();
            WeaponType weaponType = getRandomWeaponType();
            Player player = PlayerFactory.getPlayer(playerType);
            player.assignWeapon(weaponType);
            player.mission();
        }
        System.out.println(PlayerFactory.players.size());
    }

    public static PlayerType getRandomPlayerType() {
        int value = random.nextInt(0, PlayerType.values().length);
        return PlayerType.values()[value];
    }

    public static WeaponType getRandomWeaponType() {
        int value = random.nextInt(0, WeaponType.values().length);
        return WeaponType.values()[value];
    }

}

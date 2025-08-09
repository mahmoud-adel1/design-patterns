package package2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        TV tv = new TV();
        Light light = new Light();

        TurnOnTVCommand turnOnTVCommand = new TurnOnTVCommand(tv);
        TurnOffTVCommand turnOffTVCommand = new TurnOffTVCommand(tv);

        TurnOnLightCommand turnOnLightCommand = new TurnOnLightCommand(light);
        TurnOffLightCommand turnOffLightCommand = new TurnOffLightCommand(light);

        MacroCommand turnOnMacroCommands = new MacroCommand(Arrays.asList(turnOnLightCommand,turnOnTVCommand));
        MacroCommand turnOffMacroCommands = new MacroCommand(Arrays.asList(turnOffTVCommand,turnOffLightCommand));

        Remote remote = new Remote();
        remote.pressButton(turnOnMacroCommands);
        remote.pressUndo();

    }
}

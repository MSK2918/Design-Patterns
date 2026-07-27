package behavioural.command;

import java.util.ArrayList;
import java.util.List;

interface ICommand {
    void execute();
    void undo();
}

class LightCommand implements ICommand {
    private final Light light;

    public LightCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}


class Light {
    public void on() {
        System.out.println("Light on : 💡");
    }
    public void off() {
        System.out.println("Light off : 📵");
    }
}


class RemoteController {
    private final Integer numButtons = 4;
    private final List<ICommand> buttons = new ArrayList<>(numButtons);
    private final List<Boolean> buttonPressed = new ArrayList<>(numButtons);

    // by default all buttons will be null and button pressed will be false
    public RemoteController() {
        for (int i = 0; i < numButtons; i++) {
            buttons.add(i, null);
            buttonPressed.add(i, false); // false = off, true = on
        }
    }

    public void setCommand(int index, ICommand command) {
        if (index >= 0 && index < numButtons) { // only from 1 to 4
            if (buttons.get(index) != null) { // if that button already has command, then will delete that command and assign new command
                buttons.remove(index);
            }
            buttons.add(index, command); // add command
            buttonPressed.set(index, false);
        }
    }

    public void pressButton(int index) {
        // index must be > 0 and less than 4 and command should be assigned
        if (index >= 0 && index < numButtons && buttons.get(index) != null) {
            if (buttonPressed.get(index) == false) {
                buttons.get(index).execute(); // call execute for that command
            } else {
                buttons.get(index).undo(); // call undo for that command
            }
            // if button pressed is false, then make it true, or if true make it false
            buttonPressed.set(index, !buttonPressed.get(index));
        } else {
            System.out.println("No command assigned at button " + index);
        }
    }
}


public class CommandClient {

    public static void invoke () {
        // create light
        Light livingRoomLight = new Light();

        // create remote
        RemoteController remote = new RemoteController();

        // now set commands
        remote.setCommand(1, new LightCommand(livingRoomLight));

        //now press button
        remote.pressButton(1); // light on
        remote.pressButton(1); // light off

        // if u press wrong button
        remote.pressButton(2);

    }

}

package view.clock;

import javax.swing.JLabel;

import view.menu.data.setting.AddElemValue;
import view.start.world.UpdateWorld;

public interface ControlClock {

    void start(AddElemValue<JLabel> clockPanel, UpdateWorld viewWorld, AddElemValue<Boolean> stop);
}

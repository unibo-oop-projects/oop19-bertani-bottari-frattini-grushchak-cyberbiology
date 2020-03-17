package view.clock;

import javax.swing.JLabel;

import view.menu.data.setting.AddElemValue;
import view.start.world.ViewWorld;

public interface ControlClock {

    void start(AddElemValue<JLabel> clockPanel, ViewWorld viewWorld, AddElemValue<Boolean> stop);
}

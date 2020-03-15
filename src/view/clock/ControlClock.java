package view.clock;

import javax.swing.JLabel;

import view.menu.data.setting.AddElem;
import view.start.world.ViewWorld;

public interface ControlClock {

    void start(AddElem<JLabel> clockPanel, ViewWorld viewWorld, AddElem<Boolean> stop);
}

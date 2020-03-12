package view.clock;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.menu.data.setting.AddElem;
import view.start.world.ViewWorld;

public interface ControlClock {

    void start(AddElem<JPanel, JLabel> clockPanel, ViewWorld viewWorld, AddElem<JButton, Boolean> stop);
}

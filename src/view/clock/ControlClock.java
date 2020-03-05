package view.clock;

import javax.swing.JLabel;
import javax.swing.JPanel;

import view.menu.data.setting.AddElem;

public interface ControlClock {

    void updateView(AddElem<JPanel,JLabel> clockPanel , LogicClock time);


}

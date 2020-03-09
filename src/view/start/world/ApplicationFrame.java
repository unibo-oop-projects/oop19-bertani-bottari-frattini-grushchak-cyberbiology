package view.start.world;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.menu.data.setting.AddElem;

public interface ApplicationFrame {
    /*
     * shows the main frame of the application
     */
    void show();

    /*
     * @return object wordl 
     */
    ViewWorld getWorld();

    /*
     * @return object button of stop 
     */
    AddElem<JButton, Boolean> getButton();

    /*
     * @return object viewClock 
     */
    AddElem<JPanel, JLabel> getClockView();

}

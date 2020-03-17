package view.start.world;

import javax.swing.JLabel;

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
    AddElem<Boolean> getButton();

    /*
     * @return object viewClock 
     */
    AddElem<JLabel> getClockView();

}

package view.start.world;

import javax.swing.JLabel;

import view.menu.data.setting.AddElemValue;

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
    AddElemValue<Boolean> getButton();

    /*
     * @return object viewClock 
     */
    AddElemValue<JLabel> getClockView();

}

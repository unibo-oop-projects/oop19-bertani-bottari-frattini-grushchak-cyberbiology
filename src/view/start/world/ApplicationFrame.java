package view.start.world;

import javax.swing.JLabel;

import view.menu.data.setting.AddElemValue;

/**
 * Interface that will be implemented by the class that will generate the main window of the program.
 *
 */
public interface ApplicationFrame {
    /*
     * Shows the main frame of the application
     */
    void show();

    /*
     * @return object world 
     */
    UpdateWorld getWorld();

    /*
     * @return object button of stop 
     */
    AddElemValue<Boolean> getButton();

    /*
     * @return object viewClock 
     */
    AddElemValue<JLabel> getClockView();

    /*
     * @return object specific 
     */
    UpdateSpecific getSpecific();

}

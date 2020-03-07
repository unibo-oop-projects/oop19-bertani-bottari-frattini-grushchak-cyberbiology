package view.start.world;

import javax.swing.JPanel;
import view.menu.data.setting.AddElem;

public interface ViewWorld extends AddElem<JPanel, Integer> {

    /**
     * scrolls through all the cells of the graphical interface and changes 
     * their color according to the chosen or default filter.
     */
    void updateStatus();

}

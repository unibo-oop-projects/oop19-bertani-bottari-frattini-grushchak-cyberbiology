package view.menu.data.setting;

import javax.swing.JPanel;

/**
 * interface for adding graphic elements.
 * each returned element extends JPanel.
 * 
 */
public interface AddElem {

    /**
     * @return the created item of type JPanel.
     *
     */
    JPanel getelem();

    /**
     * @return the value set by that particular element.
     *
     */
    int getValue();

}

package view.menu.data.setting;

import java.awt.Component;

/**
 * interface for adding graphic elements and returning your own values.
 * @param <Y> type of value returned
 * 
 */
public interface AddElem<Y> {

    /**
     * @return the created item of type Component.
     */
    Component getElem();

    /**
     * @return the value set by that particular element.
     */
    Y getValue();

}

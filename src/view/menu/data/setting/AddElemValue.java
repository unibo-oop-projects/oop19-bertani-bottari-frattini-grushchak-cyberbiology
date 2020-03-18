package view.menu.data.setting;

/**
 * interface for adding graphic elements and returning your own values.
 * @param <Y> type of value returned
 * 
 */
public interface AddElemValue<Y> extends AddElem {

    /**
     * @return the value set by the implemented element.
     */
    Y getValue();
}

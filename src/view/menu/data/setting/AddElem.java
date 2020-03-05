package view.menu.data.setting;

/**
 * interface for adding graphic elements.
 * @param <X> type of graphic element add (JPanel, JFrame..)
 * @param <Y> type of value returned
 * 
 */
public interface AddElem<X, Y> {

    /**
     * @return the created item of type JPanel.
     *
     */
    X getElem();

    /**
     * @return the value set by that particular element.
     *
     */
    Y getValue();

}

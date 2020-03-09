package view.start.world;

public interface ViewWorld {

    /**
     * scrolls through all the cells of the graphical interface and changes 
     * their color according to the chosen or default filter.
     */
    void updateStatus();

    /**
     * @return number of updates performed by the ViewWorld class up to that time
     */
    int getCoutUpDate();

}

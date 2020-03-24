package view.start.world;

/**
 * Interface that will be implemented by the classes that will update the world interface.
 *
 */
public interface UpdateWorld {

    /**
     * Updates the graphic interface of the world, analyzing one by one the entities contained in it
     *  and coloring them according to the color obtained by the filter itself.
     */
    void updateStatus();
    
    /**
     * Updates the graphic interface of the world, analyzing one by one the entities contained in it
     *  and coloring them according to the color obtained by the filter itself.
     */
    void updateFilter(String filtername);

    /**
     * 
     * @return the number of living cells in the world.
     */
    int getCellAlive();

    /**
     * 
     * @return the number of dead cells in the world.
     */
    int getCellDeath();

    /**
     * 
     * @return the number of updates performed by the world interface.
     */
    int getCoutUpDate();

    void enablePressCells();

}

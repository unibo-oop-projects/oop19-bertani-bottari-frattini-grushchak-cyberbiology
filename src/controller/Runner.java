package controller;

import model.world.World;

public interface Runner {
    /**
     * runs operations for all the alive cells in the world simulating a day
     * @param screen
     */
    void aliveCells(World screen);
    
    /**
     *runs operations for the dead cells in the world simulating a day
     *@param screen
     */
    void deadCells(World screen);

}

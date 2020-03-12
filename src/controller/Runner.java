package controller;

import model.world.WorldImp;

public interface Runner {
    /**
     * runs operations for all the alive cells in the world simulating a day
     * @param screen
     */
    void aliveCells(WorldImp screen);
    
    /**
     *runs operations for the dead cells in the world simulating a day
     *@param screen
     */
    void deadCells(WorldImp screen);

}

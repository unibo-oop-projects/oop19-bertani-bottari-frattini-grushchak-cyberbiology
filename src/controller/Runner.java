package controller;

import model.world.WorldImp;

public interface Runner {
    /**
     * run operations for all the alive cells in the world simulating a day
     */
    void aliveCells (WorldImp screen);
    
    /**
     *run operations for the dead cells in the world simulating a day
     */
    void deadCells(WorldImp screen);

}

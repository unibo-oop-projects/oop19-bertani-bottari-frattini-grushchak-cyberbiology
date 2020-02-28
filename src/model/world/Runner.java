package model.world;

import java.util.Map;

import utils.Pair;

public interface Runner {
    /**
     * run operations for all the alive cells in the world simulating a day
     */
    public void AliveCells ();
    
    /**
     *run operations for the dead cells in the world simulating a day
     */
    public void DeadCells();

}

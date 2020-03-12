package model.world;

import model.entity.*;

public interface Square {
    
    /**
     * 
     * @return an optional with the cell if it's present in the square, or null
     */
    Entity getEntity ();
    
    /**
     * create a new cell (dead or alive) in that square
     * @param cell
     */
    void setEntity(Entity cell);
    
    /**
     * chage the flag of the entity occupation of a single square
     * @param assertion
     */
    void setSquare(boolean assertion);
    
    /**
     * 
     * @return flag of entity presence of a square
     */
    boolean getFree ();
    
}

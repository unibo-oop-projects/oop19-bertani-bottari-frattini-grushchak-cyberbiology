package model.world;

import model.entity.*;
import model.entity.cell.CellStandardImpl;

public interface Square {
    
    /**
     * 
     * @return an optional with the cell if it's present in the square, or null
     */
    Entity getEntity ();
    
    /**
     * @return the cell if a certain square, if it's present
     * @throws IllegalStateException if in the square there's a stone or is empty
     */
    CellStandardImpl getCell();
    
    /**
     * create a new cell (dead or alive) in that square
     * @param cell
     */
    void setEntity(Entity entity);
    
    /**
     * chage the flag of the entity occupation of a single square
     * @param assertion
     */
    void setSquare(boolean assertion);
    
    /**
     * @return flag of entity presence of a square
     */
    boolean getFree ();
    
}

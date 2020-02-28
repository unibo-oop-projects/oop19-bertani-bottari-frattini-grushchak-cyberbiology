package model.world;

import java.util.Optional;

import model.cell.*;

public interface Square {
    
    /**
     * 
     * @return an optional with the cell if it's present in the square, or null
     */
    public Optional<Entity> getEntity ();
    
    /**
     * create a new cell (dead or alive) in that square
     * @param cell
     */
    public void setEntity(Entity cell);
    
}

package model.world;

import java.util.Optional;

import model.entity.Entity;
import model.entity.cell.Cell;
import model.entity.cell.standard.CellStandard;

public interface Square {
    
    /**
     * 
     * @return an optional with the entity(cell or stone) if it's present in the square, or null
     */
    Optional<Entity> getEntity();
    
    /**
     * @return the cell if a certain square, elsewhere it return null
     * @throws IllegalStateException if the square is empty
     */
    CellStandard getCell();
    
    /**
     * create a new cell (dead or alive) in that square
     * @param entity
     */
    void setEntity(Entity entity);
    
}

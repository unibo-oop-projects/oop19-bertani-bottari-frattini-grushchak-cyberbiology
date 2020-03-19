package model.entity.cell;

import model.entity.Entity;

/**
 * 
 * interface for the cell method.
 * 
 * this interface is for all type of cells.
 *
 */
public interface Cell extends Entity {
    /**
     * get the type of the cell.
     * 
     * @return the {@link CellTypeName}.
     */
    CellTypeNameEnum getCellTypeName();
    
    void setX(int x);
    
    void setY(int y);
}

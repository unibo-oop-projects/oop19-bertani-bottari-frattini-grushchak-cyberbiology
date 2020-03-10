package model.world;

import model.entity.cell.CellStandardImpl;
import model.entity.Entity;
import model.entity.EntityTypeNameEnum;

public class SquareImp implements Square {

    /**
     * the occupant of each square
     */
    private Entity entity;
    /**
     * flag that indicates if the square is free or occupated
     */
    private boolean isFree = true;

    public void setSquare(boolean assertion) {
        this.isFree = assertion;
    }
    
    public boolean getFree() {
        return this.isFree;
    }
    
    @Override
    public Entity getEntity() {
        return this.entity;
    }
    
    public CellStandardImpl getCell() {
        if (this.entity.getEntityType() == EntityTypeNameEnum.CELL)
            return (CellStandardImpl) this.entity;
        else
            throw new IllegalStateException();
    }

    @Override
    public void setEntity(final Entity entity) {
        this.entity = entity;
    }

        
}

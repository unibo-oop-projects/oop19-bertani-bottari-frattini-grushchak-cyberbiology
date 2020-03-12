package model.world;

import model.entity.cell.Cell;
import model.entity.cell.standard.CellStandard;

import java.util.Optional;

import model.entity.Entity;

public class SquareImp implements Square {

    /**
     * the occupant of each square
     */
    private Optional<Entity> entity;

    
    @Override
    public Optional<Entity> getEntity() {
        return this.entity;
    }
    
    public CellStandard getCell() {
        if (this.entity.isPresent())
            return (CellStandard) this.entity.get();
        return null;
    }

    @Override
    public void setEntity(final Entity entity) {
        this.entity = Optional.of(entity);
    }

        
}

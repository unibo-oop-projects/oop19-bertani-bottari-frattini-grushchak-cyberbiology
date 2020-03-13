package model.world;

import model.entity.cell.standard.CellStandard;
import java.util.Optional;
import model.entity.Entity;

public class SquareImp implements Square {

    /**
     * the occupant of each square
     */
    private Optional<Entity> entity;
    
    public SquareImp(final Optional<Entity> entity) {
        this.entity = entity;
    }

    
    @Override
    public final Optional<Entity> getEntity() {
        return this.entity;
    }
    
    public final CellStandard getCell() {
        if (this.entity.isPresent())
            return (CellStandard) this.entity.get();
        return null;
    }

    @Override
    public void setEntity(final Entity entity) {
        this.entity = Optional.ofNullable(entity);
    }

        
}

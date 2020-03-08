package model.world;

import model.entity.*;
import model.entity.cell.*;

public class SquareImp implements Square {
    
    /**
     * the occupant of each square
     */
    private Entity entity;
    /**
     * flag that indicates if the square is free or occupated
     */
    private boolean isFree=true;

    public void setSquare(boolean assertion) {
        this.isFree=assertion;
    }
    
    public boolean getFree() {
        return this.isFree;
    }
    
    @Override
    public Entity getEntity() {
        return entity;
    }

    @Override
    public void setEntity(Entity cell) {
        this.entity=cell;
    }

        
}

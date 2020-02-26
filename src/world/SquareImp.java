package world;

import java.util.Optional;

public class SquareImp implements Square {
    
    protected Optional<Entity> entity;
    protected boolean Stone;

    @Override
    public Optional<Entity> getEntity() {
        return Optional.ofNullable(entity);
    }

    @Override
    public void setEntity(Entity cell) {
        this.entity=cell;
    }
        
       public final  isStone () {
           return this.Stone;
       }
        
    }

}

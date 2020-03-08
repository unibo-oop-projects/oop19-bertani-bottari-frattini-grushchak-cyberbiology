package model.world;

import java.util.Optional;
import model.entity.*;
import model.entity.cell.*;

public class SquareImp implements Square {
    
    protected Optional<CellStandardImpl> entity;

    @Override
    public Optional<CellStandardImpl> getEntity() {
        return entity;
    }

    @Override
    public void setEntity(Optional<CellStandardImpl> cell) {
        this.entity=cell;
    }

        
}

package model.world;

import java.util.Optional;
import model.entity.*;
import model.entity.cell.*;

public interface Square {
    
    /**
     * 
     * @return an optional with the cell if it's present in the square, or null
     */
    public Optional<CellStandardImpl> getEntity ();
    
    /**
     * create a new cell (dead or alive) in that square
     * @param cell
     */
    public void setEntity(Optional <CellStandardImpl> cell);
    
}

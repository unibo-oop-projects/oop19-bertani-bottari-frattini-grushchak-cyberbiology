package model.world;

import java.util.Optional;

import model.entity.Entity;
import model.entity.cell.standard.CellStandard;
import model.entity.stone.Stone;

/** 
 * class used for castings
 *
 */
public interface CastClass {
    
    /**
     * @param entity
     * @return Entity casted as StandardCell, or null if it isn't
     */
    CellStandard cellCast(Entity entity);
    
    /**
     * 
     * @param entity
     * @return Entity casted as Stone, or null if it isn't
     */
    Stone stoneCast(Entity entity);

}

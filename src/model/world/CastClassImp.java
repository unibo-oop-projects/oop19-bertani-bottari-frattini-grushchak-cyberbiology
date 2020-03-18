package model.world;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.standard.CellStandard;
import model.entity.stone.Stone;

public class CastClassImp implements CastClass {

    @Override
    public CellStandard cellCast(final Entity entity) {
        if (entity.getEntityType() == EntityTypeNameEnum.CELL)
            return (CellStandard) entity;
        return null;
    }

    @Override
    public Stone stoneCast(final Entity entity) {
        if (entity.getEntityType() == EntityTypeNameEnum.STONE)
            return (Stone) entity;
        return null;
    }

}

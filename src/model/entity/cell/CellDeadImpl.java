package model.entity.cell;

import model.entity.EntityTypeNameEnum;

public class CellDeadImpl extends AbstractCell implements CellDead {

    public CellDeadImpl(final int x, final int y, final EntityTypeNameEnum entityTypeName, final CellTypeNameEnum cellTypeName) {
        super(x, y, entityTypeName, cellTypeName);
    }

}

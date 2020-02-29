package model.entity.cell;

import model.entity.AbstractEntity;
import model.entity.EntityTypeNameEnum;

public abstract class AbstractCell extends AbstractEntity implements Cell {

    private final CellTypeNameEnum cellTypeName;
    private final EntityTypeNameEnum entityTypeName = EntityTypeNameEnum.CELL;

    protected AbstractCell(final int x, final int y, final EntityTypeNameEnum entityTypeName,
            final CellTypeNameEnum cellTypeName) {
        super(x, y, entityTypeName);
        this.cellTypeName = cellTypeName;
    }

    /**
     * @return the cellTypeName
     */
    public CellTypeNameEnum getCellTypeName() {
        return this.cellTypeName;
    }
}

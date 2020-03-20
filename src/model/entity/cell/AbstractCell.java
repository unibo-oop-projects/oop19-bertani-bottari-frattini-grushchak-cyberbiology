package model.entity.cell;

import model.entity.AbstractEntity;
import model.entity.EntityTypeNameEnum;

public abstract class AbstractCell extends AbstractEntity implements Cell {
    protected AbstractCell(final int x, final int y) {
        super(x, y);
    }
    @Override
    public final EntityTypeNameEnum getEntityType() {
        return EntityTypeNameEnum.CELL;
    }
    /**
     * @return the cellTypeName
     */
    public abstract CellTypeNameEnum getCellTypeName();
    /**
     * a standard setter.
     * @param x
     */
    public abstract void setX(int x);
    /**
     * a standard setter.
     * @param y
     */
    public abstract void setY(int y);
}

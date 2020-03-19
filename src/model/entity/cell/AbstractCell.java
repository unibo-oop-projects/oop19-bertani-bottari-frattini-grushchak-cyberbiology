package model.entity.cell;

import model.entity.AbstractEntity;
import model.entity.EntityTypeNameEnum;

public abstract class AbstractCell extends AbstractEntity implements Cell {
    
    protected AbstractCell(int x, int y) {
        super(x, y);
    }
    @Override
    public EntityTypeNameEnum getEntityType() {
        return EntityTypeNameEnum.CELL;
    }
    /**
     * @return the cellTypeName
     */
    public abstract CellTypeNameEnum getCellTypeName();
    /**
     * a standard setter
     */
    public abstract void setX(int x);
    /**
     * a standard setter
     */
    public abstract void setY(int y);
}

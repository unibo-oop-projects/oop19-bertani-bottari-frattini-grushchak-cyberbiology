package model.entity.cell.cellDead;

import model.entity.EntityTypeNameEnum;
import model.entity.cell.AbstractCell;
import model.entity.cell.CellTypeNameEnum;

public class CellDeadImpl extends AbstractCell implements CellDead {

    public CellDeadImpl(final int x, final int y, final EntityTypeNameEnum entityTypeName,
            final CellTypeNameEnum cellTypeName) {
        super(x, y);
    }

    @Override
    public CellTypeNameEnum getCellTypeName() {
        return CellTypeNameEnum.CELL_DEAD;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

}

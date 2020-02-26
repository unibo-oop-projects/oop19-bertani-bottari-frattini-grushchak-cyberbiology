package model.cell;

public abstract class AbstractCell extends AbstractEntity implements Cell {

    private final CellTypeName cellTypeName;

    protected AbstractCell(final int x, final int y, final EntityTypeName entityTypeName,
            final CellTypeName cellTypeName) {
        super(x, y, entityTypeName);
        this.cellTypeName = cellTypeName;
    }

    /**
     * @return the cellTypeName
     */
    public CellTypeName getCellTypeName() {
        return this.cellTypeName;
    }
}

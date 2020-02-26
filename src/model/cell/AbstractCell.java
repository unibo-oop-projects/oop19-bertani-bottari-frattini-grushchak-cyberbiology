package model.cell;

public abstract class AbstractCell extends AbstractEntity implements Cell {

    private final CellTypeNameEnum cellTypeName;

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

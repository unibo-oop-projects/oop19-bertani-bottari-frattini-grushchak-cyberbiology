
package model.cell;

public abstract class AbstractEntity implements Entity {
    /**
     * the x of the entity.
     */
    private int x;
    /**
     * the x of the entity.
     */
    private int y;
    /**
     * the type of the entity.
     */
    private final EntityTypeName entityTypeName;

    /**
     * 
     * @param x              the x of the entity
     * @param y              the y of the entity
     * @param entityTypeName the type of the entity
     */
    protected AbstractEntity(final int x, final int y, final EntityTypeName entityTypeName) {
        this.x = x;
        this.y = y;
        this.entityTypeName = entityTypeName;
    }

    @Override
    public abstract EntityTypeName getTypeEntity();

    @Override
    public abstract int getPositionX();

    @Override
    public abstract int getPositionY();
}

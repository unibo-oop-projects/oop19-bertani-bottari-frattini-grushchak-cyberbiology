
package model.entity;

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
    private final EntityTypeNameEnum entityTypeName;

    /**
     * 
     * @param x              the x of the entity
     * @param y              the y of the entity
     * @param entityTypeName the type of the entity
     */
    protected AbstractEntity(final int x, final int y, final EntityTypeNameEnum entityTypeName) {
        this.x = x;
        this.y = y;
        this.entityTypeName = entityTypeName;
    }

    /**
     * @return the x
     */
    public int getX() {
        return this.x;
    }

    /**
     * @return the y
     */
    public int getY() {
        return this.y;
    }
    /**
     * some entity can move like stone, but u can overwrite ;).
     */
    public void setX() {
        throw new IllegalCallerException();
    }
    /**
     * some entity can move like stone, but u can overwrite ;).
     */
    public void setY() {
        throw new IllegalCallerException();
    }

    /**
     * @return the entityTypeName
     */
    public EntityTypeNameEnum getEntityType() {
        return this.entityTypeName;
    }
}


package model.entity;

public abstract class AbstractEntity implements Entity {
    /**
     * the x of the entity.
     */
    protected int x;
    /**
     * the x of the entity.
     */
    protected int y;
    /**
     * 
     * @param x              the x of the entity
     * @param y              the y of the entity
     * @param entityTypeName the type of the entity
     */
    protected AbstractEntity(final int x, final int y) {
        this.x = x;
        this.y = y;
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
     * @param x the x to set
     */
    protected void setX(int x) {
        this.x = x;
    }

    /**
     * @param y the y to set
     */
    protected void setY(int y) {
        this.y = y;
    }

    /**
     * @return the entityTypeName
     */
    public abstract EntityTypeNameEnum getEntityType();
}

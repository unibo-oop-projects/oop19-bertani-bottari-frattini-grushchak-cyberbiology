package model.cell;

/**
 * generic interface for entities the entity is anything present in a square of
 * the world.
 *
 */
public interface Entity {
    /**
     * Get the {@link EntityTypeName} of the {@link Entity}.
     * @return the type of the entity.
     */
    EntityTypeName getTypeEntity();
    /**
     * Get the X of the {@link Entity} on the map.
     * @return the X of the word;
     */
    int getPositionX();
    /**
     * Get the Y of the {@link Entity} on the map.
     * @return the Y of the word;
     */
    int getPositionY();
}

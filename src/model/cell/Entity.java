/**
 * 
 */
package model.cell;

/**
 * generic interface for entities the entity is anything present in a square of
 * the world.
 *
 */
public interface Entity {

    TypeEntity getTypeEntity();

    int getPositionX();

    void setPositionX(int positionX);

    int getPositionY();

    void setPositionY(int positionY);

    Color getColor();
}

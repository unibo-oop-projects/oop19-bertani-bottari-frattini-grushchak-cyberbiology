/**
 * 
 */
package model.cell;

/**
 * @author samu
 *
 */
public abstract class EntityImpl implements Entity {
    
    
    TypeEntity getTypeEntity();

    int getPositionX();

    void setPositionX(int positionX);

    int getPositionY();

    void setPositionY(int positionY);

    Color getColor();

}

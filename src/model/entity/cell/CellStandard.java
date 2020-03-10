package model.entity.cell;

/**
 * 
 *the standard interface for the main protagonist of the game of life.
 *
 */


import model.direction.DirectionEnum;
import model.entity.cell.fields.Action;
import model.entity.cell.fields.Age;
import model.entity.cell.fields.EnergyTypeEnum;
import model.entity.cell.fields.Genome;
import model.entity.cell.fields.Obtainable;

public interface CellStandard extends Cell, Genome, Age, Action, Obtainable {
    /**
     * a standard setter.
     * 
     * @param x the new x.
     */
    void setX(int x);

    /**
     * a standard setter.
     * 
     * @param y the new y
     */
    void setY(int y);

    /**
     * a standard getter to take the direction.
     * 
     * @return the direction
     */
    DirectionEnum getDirection();

    /**
     * a standard setter.
     * 
     * @param direction
     */
    void setDirection(DirectionEnum direction);

    /**
     * the main method . start the cell work with gene.
     */
    void run();
    /**
     * 
     * @return
     *  a copy of the cell
     */
    CellStandardImpl makeChild();
}

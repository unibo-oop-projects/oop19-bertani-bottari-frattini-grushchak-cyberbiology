package model.entity.cell.standard;

/**
 * 
 *the standard interface for the main protagonist of the game of life.
 *
 */


import model.direction.DirectionEnum;
import model.entity.cell.Cell;
import model.entity.cell.standard.action.Action;
import model.entity.cell.standard.age.Age;
import model.entity.cell.standard.genome.Genome;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;
import model.entity.cell.standard.obtainable.Obtainable;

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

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

public interface CellStandard extends Cell, Genome, Age, Action {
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
     * 
     * a standard getter.
     * 
     * @return energy
     */
    int getEnergy();

    /**
     * 
     * a standard getter.
     * 
     * @return mineral
     */
    int getMineral();

    /**
     * add or subtract (with a MAX and a MIN(0) ) to energy.
     * 
     * @param value      an int to add (or subtract) to the energy of the cell.
     * @param energyType the type of the energy added.
     */
    void incrementEnergy(int value, EnergyTypeEnum energyType);

    /**
     * add or subtract (with a MAX and a MIN(0) ) to mineral.
     * 
     * @param value an int to add (or subtract) to the mineral of the cell.
     */
    void incrementMineral(int value);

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

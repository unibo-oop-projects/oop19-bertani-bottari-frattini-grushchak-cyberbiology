package model.entity.cell.fields;

import model.entity.cell.CellStandardImpl;

public interface ActionsManipulation extends Action {
    /**
     * kill the cell, comunicate with the world and create a dead cell.
     */
    void becomeDead();
    /**
     * 
     * @param cellStandardImpl
     * @return the copy of the cell
     */
    CellStandardImpl dupicate(CellStandardImpl cellStandardImpl);
    //TODO
    void reproduce();

}

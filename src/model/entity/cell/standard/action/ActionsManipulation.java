package model.entity.cell.standard.action;

import model.entity.cell.standard.CellStandardImpl;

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

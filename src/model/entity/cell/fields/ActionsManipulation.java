package model.entity.cell.fields;

public interface ActionsManipulation extends Action {
    /**
     * kill the cell, comunicate with the world and create a dead cell.
     */
    void becomeDead();
    /**
     * TODO
     */
    void reproduce();

}

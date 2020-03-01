package model.entity.cell.fields;

public interface Actions {
    /**
     * kill the cell, comunicate with the world and create a dead cell.
     */
    void becomeDead();

    void reproduce();

}

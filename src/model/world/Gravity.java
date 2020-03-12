package model.world;


public interface Gravity {
    /**
     * method that simulates gravity for dead cells
     * @param x
     * @param y
     */
    void cellFallingDown (int x, int y);

}

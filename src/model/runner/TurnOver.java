package model.runner;
import model.world.WorldImp;

/**
 * 
 * class that starts the siulation.
 *
 */
public class TurnOver {

    private final RunnerImp starter;
    private int iteration = 0;

    /**
     * default constructor for TurnOver.
     * @param screen the world to work with
     */
     public TurnOver(final WorldImp screen) {
         starter = new RunnerImp(screen);
     }

     /**
      * method that runs all cells in the simulation.
      */
    public final void start() {
        iteration++;
        starter.aliveCells();
        starter.deadCells();
    }

    /**
     * 
     * @return number of iterations 'til now.
     */
    public final int getIteration() {
        return iteration;
    }
}

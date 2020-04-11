package model;
import model.runner.RunnerImp;
import model.world.WorldImp;

public class ModelImpl implements Model {

    private final RunnerImp starter;
    private int iteration = 0;

     public ModelImpl(final WorldImp screen) {
         starter = new RunnerImp(screen);
     }

    @Override
    public final void start() {
        iteration++;
        starter.aliveCells();
        starter.deadCells();
    }

    @Override
    public final int getIteration() {
        return iteration;
    }
}

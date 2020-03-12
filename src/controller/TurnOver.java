package controller;
import model.world.*;

public class TurnOver {

    public final void start(final World screen) {

        RunnerImp starter = new RunnerImp();
        while (true) {
            starter.aliveCells(screen);
            starter.deadCells(screen);
        }
    }

}

package controller;
import model.world.*;

public class TurnOver {

    public final void start(final World screen) {

        RunnerImp starter = new RunnerImp();
        for (int i = 0; i < 20; i++) {
            starter.aliveCells(screen);
            starter.deadCells(screen);
        }
    }

}

package controller;
import model.world.*;

public class TurnOver {

    private final RunnerImp starter;
    
     TurnOver(final WorldImp screen) {
         starter = new RunnerImp(screen);
     }

    public final void start(final World screen) {
        for (int i = 0; i < 20; i++) {
            starter.aliveCells();
            starter.deadCells();
        }
    }
}

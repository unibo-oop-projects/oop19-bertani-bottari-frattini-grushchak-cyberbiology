package controller;
import data.DataProgramImpl;
import model.world.WorldImp;

public class TurnOver {

    private final RunnerImp starter;
    private static int upDateFrame = new DataProgramImpl().getUpDateView();

     public TurnOver(final WorldImp screen) {
         starter = new RunnerImp(screen);
     }

    public final void start() {
        for (int i = 0; i < upDateFrame; i++) {
            starter.aliveCells();
            starter.deadCells();
        }
    }
}

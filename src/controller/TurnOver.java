package controller;
import date.DataProgram;
import model.world.*;

public class TurnOver {

    private DataProgram data = new DataProgram();
    private WorldImp screen = new WorldImp(data.getWorldHeight(), data.getWorldWidth());

    public final void start() {

        RunnerImp starter = new RunnerImp();
        while (true) {
            starter.aliveCells(screen);
            starter.deadCells(screen);
        }
    }

}

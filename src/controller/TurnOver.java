package controller;
import model.world.*;

public class TurnOver {
    
    private WorldImp screen = new WorldImp(100, 80);
    
    public final void start() {
  
        RunnerImp starter = new RunnerImp();
        while (true) {
            starter.aliveCells(screen);
            starter.deadCells(screen);
        }
    }
    
}

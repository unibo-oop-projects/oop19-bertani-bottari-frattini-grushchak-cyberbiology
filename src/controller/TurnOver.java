package controller;
import model.world.*;

public class TurnOver {
    
    WorldImp world= new WorldImp(100, 80);
    
    public void start () {
        
        RunnerImp starter=new RunnerImp();
        while (true) {
            starter.AliveCells();
            starter.DeadCells();
        }
    }
    
}

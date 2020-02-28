package controller;
import java.awt.Dimension;
import java.util.Map;

import model.world.*;

public class TurnOver {
    
    WorldImp world= new WorldImp(new Dimension (100, 80));
    Map map = world.getMap();
    
    public void start () {
        
        RunnerImp starter=new RunnerImp();
        while (true) {
            starter.AliveCells(map);
            starter.DeadCells(map);
        }
    }
    
}

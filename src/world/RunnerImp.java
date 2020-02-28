package world;
import java.util.HashMap;
import java.util.Map;

import utils.Pair;
import world.WorldImp;

public class RunnerImp implements Runner {

    

    @Override
    public void AliveCells() {
        map.values().stream().filter(v -> v.getEntity()== Entity.alive);
        WorldImp.getMap();
        // TODO Auto-generated method stub
        
    }

    @Override
    public void DeadCells() {
        Gravity gravity = new GravityImp();
        WorldImp.getMap()
                .keySet()
                .stream()
                .filter(p-> WorldImp.getMap().get(p).getEntity()==Entity.celldead)
                .forEach(p -> gravity.CellFallingDown(p.getFirst(), p.getSecond(), WorldImp.getMap()));

        
    }

}

package model.world;
import java.util.HashMap;
import java.util.Map;

import model.entity.cell.*;
import model.world.WorldImp;

public class RunnerImp implements Runner {

    

    @Override
    public void AliveCells() {
        map.values().stream().filter(v -> v.getEntity()== Entity.alive);
        WorldImp.world.keySet().stream().filter(p -> WorldImp.world.get(p).getEntity() == CellTypeNameEnum.CELL_STANDARD_ALIVE);
        // TODO Auto-generated method stub
        
    }

    @Override
    public void DeadCells() {
        Gravity gravity = new GravityImp();
        WorldImp.world
                .keySet()
                .stream()
                .filter(p-> WorldImp.world.get(p).getEntity()==CellTypeNameEnum.CELL_DEAD)
                .forEach(p -> gravity.CellFallingDown(p.getX(), p.getY()));

        
    }

}

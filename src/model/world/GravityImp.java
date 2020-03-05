package model.world;
import java.util.Optional;

import model.direction.*;
import model.entity.cell.CellStandardImpl;
import utilities.Pair;

public class GravityImp implements Gravity {
    
    @Override
    public void CellFallingDown(int x, int y) {
       DirectionEnum direction= DirectionEnumImpl.SOUTH;
       tryMoveCell(x, y, direction);
    }
    
    private void tryMoveCell(int x, int y, DirectionEnum direction) {
        int i=x+direction.movementAlongX();
        int j=y+direction.movementAlongY();
        if (WorldImp.world.get(new Pair <>(i, j)).getEntity()==null) {
            Optional <CellStandardImpl> cell=WorldImp.world.get(new Pair <>(x, y)).getEntity();
            WorldImp.world.get(new Pair<>(i, j)).setEntity(cell);
        }
    }
}

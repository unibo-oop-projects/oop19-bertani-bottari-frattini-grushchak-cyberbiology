package model.world;
import java.util.Map;

import model.direction.*;
import utilities.Pair;

public class GravityImp implements Gravity {
    
    @Override
    public void CellFallingDown(int x, int y, Map <Pair<Integer, Integer>, SquareImp> map) {
       DirectionEnum direction= DirectionEnumImpl.SOUTH;
       tryMoveCell(x, y, direction, map);
    }
    
    private void tryMoveCell(int x, int y, DirectionEnum direction, Map <Pair<Integer, Integer>, SquareImp> map) {
        int i=x+direction.movementAlongX();
        int j=y+direction.movementAlongY();
        if (map.get(new Pair <>(i, j)).getEntity()==null) {
            Entity cell=map.get(new Pair <>(x, y)).getEntity();
            map.get(new Pair<>(i, j)).setEntity(cell);
        }
    }
}

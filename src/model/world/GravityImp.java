package model.world;

import model.direction.*;
import model.entity.Entity;
import utilities.Pair;

public class GravityImp implements Gravity {
    
    @Override
    public void cellFallingDown(final WorldImp screen, final int x, final int y) {
       DirectionEnum direction = DirectionEnum.SOUTH;
       tryMoveCell(screen, x, y, direction);
    }
    
    private void tryMoveCell(final WorldImp screen, final int x, final int y, final Direction direction) {
        
        int i = x + direction.movementAlongX();
        int j = y + direction.movementAlongY();
        if (screen.getMap().get(new Pair<>(i, j)).getEntity().isEmpty()) {
            Entity cell = WorldImp.world.get(new Pair<>(x, y)).getEntity().get();
            screen.getMap().get(new Pair<>(i, j)).setEntity(cell);
        }
    }
}

package model.gravity;

import java.util.Optional;

import model.direction.Direction;
import model.direction.DirectionEnum;
import model.entity.cell.cellDead.CellDead;
import model.world.World;
import utilities.Pair;

public class GravityImp implements Gravity {

    private final World screen;

    public GravityImp(final World world) {
        this.screen = world;
    }

    @Override
    public final void cellFallingDown(final CellDead cell) {
       int x = cell.getX();
       int y = cell.getY();
       DirectionEnum direction = DirectionEnum.SOUTH;
       tryMoveCell(x, y, direction, cell);
    }

    private void tryMoveCell(final int x, final int y, final Direction direction, final CellDead cell) {
        int w = x + direction.movementAlongX();
        int h = y + direction.movementAlongY();
        if (screen.getMap().get(new Pair<>(w, h)).getEntity().isEmpty()) {
            screen.getSquare(w, h).setEntity(Optional.of(cell));
            cell.setX(w);
            cell.setY(h);
            screen.removeCell(x, y);
        }
    }
}

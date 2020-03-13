package model.world;

import model.direction.Direction;
import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.stone.Stone;
import model.entity.cell.Cell;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.cellDead.CellDeadImpl;
import utilities.Pair;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


public class WorldImp implements World {
    /**
     * the map that contains the grid with all the cells 
     */
    private static Map<Pair<Integer, Integer>, SquareImp> map = new HashMap<>();
    /**
     * tracks number of alive cells in all the world
     */
    private static int counterAliveCells = 0;
    
    /**
     * tracks number of death cells in all the world
     */
    private static int counterDeadCells = 0;
    
    /**
     * size of the world
     */
    private Dimension size;

    /**
     * start the world, add stones in the height borders and add some cells in random positions
     * @param height
     * @param width
     */
    public WorldImp(final int height, final int width) {
        this.size = new Dimension(height, width);
         for (int i = 0; i < size.height; i++) {
            for (int j = 0; j < size.width; j++) {
                SquareImp sq = new SquareImp();
                map.put(new Pair<>(i, j), sq);
            }
        }
         for (int j = 0; j < size.width; j++) {
            this.getSquare(0, j).setEntity(new Stone(0, j, EntityTypeNameEnum.STONE));
            this.getSquare(size.height - 1, j).setEntity(new Stone(size.height - 1, j, EntityTypeNameEnum.STONE));
        }
    }

    @Override
    public final void makeCellDeath(final int x, final int y) {
        Square sq = map.get(new Pair<>(x, y));
        final Entity celldead = new CellDeadImpl(x, y, EntityTypeNameEnum.CELL, CellTypeNameEnum.CELL_DEAD);
        sq.setEntity(celldead);
        counterDeadCells++;
        counterAliveCells--;
    }

    @Override
    public final void removeCell(final int x, final int y) {
        this.getSquare(x, y).setEntity(null);
    }

    @Override
    public final void tryMoveCell(final int x, final int y, final Direction direction) {
        int i = x + direction.movementAlongX();
        int j = y + direction.movementAlongY();
        if (this.getSquare(i, j).getEntity().isEmpty()) {
            Optional<Entity> cell = this.getSquare(x, y).getEntity();
            if (cell.isPresent()) {
                this.getSquare(i, j).setEntity(cell.get());
            } else {
                this.getSquare(i, j).setEntity(null);
            }
        }
    }

    @Override
    public final boolean isThereFreeSpaceAround(final int x, final int y) {
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i == x && j == y) {
                    continue;
                }
                if (j < 0) {
                    j = size.height - 1;
                } else if (j == size.height) {
                    j = 0;
                }
                Square sq = this.getSquare(i, j);
                if (sq == null) {
                    throw new IllegalStateException();
                }
                if (sq.getEntity().isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void putCell(final int x, final int y, final Entity cell, final Direction direction) {
        int i = x + direction.movementAlongX();
        int j = y + direction.movementAlongY();
        if (this.getSquare(i, j).getEntity().isEmpty()) {
            this.getSquare(i, j).setEntity(cell);
            counterAliveCells++;
        }
        else {
            Pair<Integer, Integer> p = spaceAroundCell(x, y);
            if (p != null) {
                map.get(p).setEntity(cell);
                counterAliveCells++;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override
    public final EntityTypeNameEnum getType(final int x, final int y) {
        if (this.getSquare(x, y).getEntity().isPresent()) {
            return this.getSquare(x, y).getEntity().get().getEntityType();
        }
        throw new IllegalStateException();
    }

    @Override
    public final CellTypeNameEnum getCellType(final int x, final int y) {
        if (this.getType(x, y) == EntityTypeNameEnum.CELL) {
            Cell cell = (Cell) this.getSquare(x, y).getEntity().get();
            return cell.getCellTypeName();
        }
            throw new IllegalStateException();
    }

    private Pair<Integer, Integer> spaceAroundCell(final int x, final int y) {
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i == x && j == y) {
                    continue;
                }
                if (j < 0) {
                    j = size.height - 1;
                } else if (j == size.height) {
                    j = 0;
                }
                if (this.getSquare(i, j).getEntity().isEmpty()) {
                    return new Pair<>(i, j);
                }
                }
        }
        return null; 
    }


    @Override
    public final Map<Pair<Integer, Integer>, SquareImp> getMap() {
        return WorldImp.map;
    }


    @Override
    public final int getWorldHeight() {
        return size.height;
    }


    @Override
    public final  int getWorldWidth() {
        return size.width;
    }

    @Override
    public final SquareImp getSquare(final int x, int y) {
        if (x < this.size.height) {
            if (y >= this.size.width) {
                y = y - this.size.width;
            }
        return map.get(new Pair<>(x, y));
        }
        throw new IllegalStateException();
    }

    @Override
    public final int getAliveCells() {
        return counterAliveCells;
    }

    @Override
    public final int getDeadCells() {
        return counterDeadCells;
    }

}

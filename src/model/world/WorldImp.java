package model.world;

import model.direction.Direction;
import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.stone.Stone;
import model.entity.cell.Cell;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.cellDead.CellDeadImpl;
import model.entity.cell.standard.CellStandardBuilderImpl;
import utilities.Pair;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;


public class WorldImp implements World {
    /**
     * the map that contains the grid with all the cells 
     */
    protected static Map<Pair <Integer, Integer>, SquareImp> world = new HashMap<>();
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
        this.size.height = height;
        this.size.width = width;
         for (int i = 0; i < size.height; i++) {
            for (int j = 0; j < size.width; j++) {
                SquareImp sq = new SquareImp();
                world.put(new Pair<>(i, j), sq);
            }
        }
         for (int j = 0; j < size.width; j++) {
            this.getSquare(0, j).setEntity(new Stone(0, j, EntityTypeNameEnum.STONE));
            this.getSquare(size.width - 1, j).setEntity(new Stone(size.height - 1, j, EntityTypeNameEnum.STONE));
        }

         Random random = new Random();
         int x = random.nextInt(this.size.height- 1 ) + 1;
         int y = random.nextInt(this.size.width - 1) + 1;
         if (this.getSquare(x, y).getEntity().isEmpty()) {
             FirstCell cell = new FirstCell();
             
             
             this.getSquare(x, y).setEntity((Entity) );
         }
    }

    @Override
    public void makeCellDeath(final int x, final int y) {
        Square sq = world.get(new Pair<>(x, y));
        Entity celldead = new CellDeadImpl(x, y, EntityTypeNameEnum.CELL, CellTypeNameEnum.CELL_DEAD);
        sq.setEntity(celldead);
        counterDeadCells++;
        counterAliveCells--;
    }

    @Override
    public void removeCell(final int x, final int y) {
        this.getSquare(x, y).setEntity(null);
    }

    @Override
    public void tryMoveCell(final int x, final int y, final Direction direction) {
        int i = x + direction.movementAlongX();
        int j = y + direction.movementAlongY();
        if (this.getSquare(i, j).getEntity().isPresent()) {
            Optional<Entity> cell = this.getSquare(x, y).getEntity();
            if (cell.isPresent())
                this.getSquare(i, j).setEntity(cell.get());
            else
                this.getSquare(i, j).setEntity(null);
        }
    }

    @Override
    public boolean isThereFreeSpaceAround(int x, int y) {
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i == x && j == y)
                    continue;
                if (j < 0)    //per creare circolarita' nel mondo
                    j=size.height-1;
                else if (j==size.height)
                    j = 0;
                Square sq=this.getSquare(i, j);
                if (sq == null)
                    throw new IllegalStateException();
                if (sq.getEntity().isEmpty())
                    return true;
            }
        }
        return false;
    }

    @Override
    public void putCell(final int x, final int y, final Entity cell, final Direction direction) {
        int i = x + direction.movementAlongX();
        int j = y + direction.movementAlongY();
        if (this.getSquare(i, j).getEntity().isEmpty()) {
            this.getSquare(i, j).setEntity(cell);
            counterAliveCells++;
        }
        else {
            Pair<Integer, Integer> p = spaceAroundCell(x, y);
            if (p != null) {
                world.get(p).setEntity(cell);
                counterAliveCells++;
            }
        }
    }

    @Override
    public EntityTypeNameEnum getType(final int x, final int y) {
        if (this.getSquare(x, y).getEntity().isPresent())
            return this.getSquare(x, y).getEntity().get().getEntityType();
        throw new IllegalStateException();
    }

    @Override
    public CellTypeNameEnum getCellType(final int x, final int y) {
        if (this.getType(x, y) == EntityTypeNameEnum.CELL) {
            Cell cell = (Cell) this.getSquare(x, y).getEntity().get();
            return cell.getCellTypeName();
        }
            throw new IllegalStateException();
    }

    private Pair<Integer, Integer> spaceAroundCell(final int x, final int y) {
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i == x && j == y)
                    continue;
                if (j < 0)    //per avere il mondo circolare
                    j = size.height - 1;
                else if (j == size.height)
                    j = 0;
                if (this.getSquare(x, y).getEntity().isPresent())
                    return new Pair<>(i, j);
                }
        }
        return null; 
    }


    @Override
    public  Map<Pair<Integer, Integer>, SquareImp> getMap() {
        return WorldImp.world;
    }


    @Override
    public int getWorldHeight() {
        return size.height;
    }


    @Override
    public int getWorldWidth() {
        return size.width;
    }

    @Override
    public SquareImp getSquare(final int x, final int y) {
        return world.get(new Pair<>(x, y));
    }

    @Override
    public int getAliveCells() {
        return counterAliveCells;
    }

    @Override
    public int getDeadCells() {
        return counterDeadCells;
    }

}




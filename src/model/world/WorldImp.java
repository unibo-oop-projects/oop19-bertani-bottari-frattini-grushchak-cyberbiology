package model.world;

import model.direction.*;
import model.entity.*;
import model.entity.stone.*;
import model.entity.cell.*;
import utilities.Pair;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


public class WorldImp implements World {
    
    public static Map <Pair <Integer, Integer>, SquareImp> world = new HashMap<>();
    protected static int counterAliveCells=0;
    protected static int counterDeathCells=0;
    
    private Dimension size;
    
    public WorldImp (int height, int width) {
        this.size.height=height;
        this.size.width=width;
         for (int i=0; i<size.height; i++) {
            for (int j=0; j<size.width; j++) {
                SquareImp sq=new SquareImp ();
                world.put(new Pair <>(i, j), sq);
            }
        }
        for (int j=0; j<size.width; j++) {            
            this.getSquare(0, j).setEntity(new Stone(0, j, EntityTypeNameEnum.STONE));
            this.getSquare(0, size.width-1).setSquare(false);
            this.getSquare(size.width-1, j).setEntity(new Stone(size.height-1, j, EntityTypeNameEnum.STONE));
            this.getSquare(0, size.width-1).setSquare(false);
        }
    }

    @Override
    public void makeCellDeath(int x, int y) {
        Square sq = world.get(new Pair<>(x, y));
        Entity celldead=new CellStandardImpl (y, y, EntityTypeNameEnum.CELL, CellTypeNameEnum.CELL_DEAD, DirectionEnum.SOUTH, 0, 0, null, null);
        sq.setEntity(celldead);
        counterDeathCells++;
        counterAliveCells--;
        
    }

    @Override
    public void removeCell(int x, int y) {
        this.getSquare(x, y).setSquare(true);
        this.getSquare(x, y).setEntity(null);
    }

    @Override
    public void tryMoveCell(int x, int y, Direction direction) {
        int i=x+direction.movementAlongX();
        int j=y+direction.movementAlongY();
        if (this.getSquare(i, j).getFree()) {
            Entity cell=this.getEntity(x, y);
            this.getSquare(i, j).setEntity(cell);
            this.getSquare(i, j).setSquare(false);
        }
    }

    @Override
    public boolean isThereFreeSpaceAround(int x, int y) {
        for (int i=x-1; i<=x+1; i++) {
            for (int j=y-1; j<=y+1; j++) {
                if (i==x && j==y)
                    continue;
                if (j<0)    //per creare circolarita' nel mondo
                    j=size.height-1;
                else if (j==size.height)
                    j=0;
                Square sq=this.getSquare(i, j);
                if (sq==null)
                    throw new IllegalStateException();
                if (sq.getFree())
                    return true;
            }
        }
        return false;
    }

    @Override
    public void putCell(int x, int y, Entity cell, Direction direction) {
        int i=x+direction.movementAlongX();
        int j=y+direction.movementAlongY();
        if (this.getSquare(i, j).getFree()) {
            this.getSquare(i, j).setEntity(cell);
            this.getSquare(i, j).setSquare(false);
            counterAliveCells++;
        }
        else {
            Pair <Integer, Integer> p=SpaceAroundCell(x, y);
            if (p!=null) {
                world.get(p).setEntity(cell);
                world.get(p).setSquare(false);
                counterAliveCells++;
            }
        }  
    }

    @Override
    public EntityTypeNameEnum getType(int x, int y) {
       return this.getEntity(x, y).getEntityType();
    }
    
    @Override
    public CellTypeNameEnum getCellType (int x, int y) {
        if (this.getType(x, y) == EntityTypeNameEnum.CELL) {
            AbstractCell cell = (AbstractCell) this.getEntity(x, y);
            return cell.getCellTypeName();
        }
        else
            throw new IllegalStateException();
            
    }

    private Pair<Integer, Integer> SpaceAroundCell (int x, int y) {
        for (int i=x-1; i<=x+1; i++) {
            for (int j=y-1; j<=y+1; j++) {
                if (i==x && j==y)
                    continue;
                if (j<0)    //per avere il mondo circolare
                    j=size.height-1;
                else if (j==size.height)
                    j=0;
                if (this.getSquare(x, y).getFree())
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
    public Entity getEntity(int x, int y) {
        return this.getSquare(x, y).getEntity();
    }


    @Override
    public SquareImp getSquare(int x, int y) {
        return world.get(new Pair<>(x, y));
    }
    
}




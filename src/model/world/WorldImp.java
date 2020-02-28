package model.world;
import model.direction.*;
import utilities.Pair;

import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


public class WorldImp implements World {
    
    public static Map <Pair <Integer, Integer>, SquareImp> world = new HashMap<>();
    protected int counterAliveCells=0;
    protected int counterDeathCells=0;
    
    private Dimension size;
    
    public WorldImp (int height, int width) {
        this.size.height=height;
        this.size.width=width;
         for (int i=0; i<size.height; i++) {
            for (int j=0; j<size.width; j++) {
                SquareImp sq=new SquareImp ();
                //sq.setTerrain((i * size.height) / World.MAX_MINERAL, (World.MAX_LIGHT / size.height) * i);
                world.put(new Pair <>(i, j), sq);
            }
        }
        
    }


    @Override
    public Optional <Entity> getCell(int x, int y) {
        return Optional.ofNullable(world.get(new Pair<>(x, y)).getEntity());

    }

    @Override
    public void makeCellDeath(int x, int y) {
        Square sq = world.get(new Pair<>(x, y));
        sq.setEntity(new Entity.dead);
        this.counterDeathCells++;
        this.counterAliveCells--;
        
    }

    @Override
    public void removeCell(int x, int y) {
        SquareImp sq=world.get(new Pair<>(x, y));
        sq.entity=null;

    }

    @Override
    public void tryMoveCell(int x, int y, DirectionEnum direction) {
        int i=x+direction.movementAlongX();
        int j=y+direction.movementAlongY();
        if (this.getCell(i, j)==null) {
            Entity cell=this.getCell(x, y);
            world.get(new Pair<>(i, j)).setEntity(cell);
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
                Pair <Integer, Integer>p=new Pair <>(i, j);
                Square sq=world.get(p);
                if (sq==null)
                    throw new IllegalStateException();
                if (sq.getEntity()==null)
                    return true;
            }
        }
        return false;
    }

    @Override
    public void PutCell(int x, int y, Entity Cell, DirectionEnum direction) {
        int i=x+direction.movementAlongX();
        int j=y+direction.movementAlongY();
        if (this.getCell(i, j)==null) {
            world.get(new Pair <>(i, j)).setEntity(Cell);
            this.counterAliveCells++;
        }
        else {
            Pair <Integer, Integer> p=SpaceAroundCell(x, y);
            if (p!=null) {
                world.get(p).setEntity(Cell);
                this.counterDeathCells++;
            }
        }  
    }

    @Override
    public Type getType(int x, int y) {
       Entity entity=this.getCell(x, y);
       return null;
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
                if (this.getCell(i, j)==null)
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


    
    }




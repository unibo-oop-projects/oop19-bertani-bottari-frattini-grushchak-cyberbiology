package world;
import model.direction.*;

import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import utils.Pair;

public class WorldImp implements World {
    
    public Map <Pair <Integer, Integer>, SquareImp> world =new HashMap<>();
    //private static final int MAX_LIGHT=100;
    //private static final int MAX_MINERAL=80;
    
    private static Dimension size;

    @Override
    public void create(final Dimension size) {
        WorldImp.size = size;
        for (int i=0; i<size.height; i++) {
            for (int j=0; j<size.width; j++) {
                SquareImp sq=new SquareImp ();
                //sq.setTerrain((i * size.height) / World.MAX_MINERAL, (World.MAX_LIGHT / size.height) * i);
                world.put(new Pair <>(i, j), sq);
            }
        }

    }

    @Override
    public Dimension getSize() {
        return WorldImp.size;
    }

    @Override
    public Optional getCell(int x, int y) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void makeCellDeath(int x, int y) {
        Square sq = world.get(new Pair<>(x, y));
        sq.setEntity(new Entity.dead);
        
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
        SquareImp sq=world.get(new Pair<>(i, j));
        if (sq.getEntity()==null) {
            Entity cell=world.get(new Pair<>(i, j)).getEntity();
            sq.setEntony(cell); 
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
        if (world.get(new Pair<>(i, j)).getEntity()==null)
            world.get(new Pair <>(i, j)).setEntity(Cell);
        else {
            Pair <Integer, Integer> p=SpaceAroundCell(x, y);
            if (p!=null) 
                world.get(p).setEntity(Cell);
        }  
    }

    @Override
    public Type getType(int x, int y) {
       Entity entity=world.get(new Pair<>(x, y)).getEntity();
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
                if (world.get(new Pair<>(i, j)).getEntity()==null)
                    return new Pair<>(i, j);                             
            }
        }
        return null;   
    }

    
    
    }




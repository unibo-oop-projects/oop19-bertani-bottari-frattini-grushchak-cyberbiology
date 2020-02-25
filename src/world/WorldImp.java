package world;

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
                Square sq=new SquareImp ();
                sq.setTerrain((i * size.height) / World.MAX_MINERAL, (World.MAX_LIGHT / size.height) * i);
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
        sq.setEntony(new Entony.dead);
        
    }

    @Override
    public void removeCell(int x, int y) {
        SquareImp sq=world.get(new Pair<>(x, y));
        sq.cell=null;

    }

    @Override
    public void tryMoveCell(int x, int y, Direction direction) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean isThereFreeSpaceAround(int x, int y) {
        for (int i=(x==0?x:x-1); i<(x==size.height?x:x+1); i++) {
            for (int j=(y==0?y:y-1); j<(y==size.width?y:y+1); j++) {
                if (i==x && j==y)
                    continue;
                Pair <Integer, Integer>p=new Pair <>(i, j);
                Square sq=world.get(p);
                if (sq.getEntony()==null)
                    return true;
            }
        }
        return false;
    }

    @Override
    public void PutCell(int x, int y, Entony Cell, Direction direction) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Type getType(int x, int y) {
        // TODO Auto-generated method stub
        return null;
    }


}

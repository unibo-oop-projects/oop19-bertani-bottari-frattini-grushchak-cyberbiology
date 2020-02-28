package model.world;

import java.util.Map;

import utilities.Pair;


public interface Gravity {
    
    public void CellFallingDown (int x, int y, Map <Pair<Integer, Integer>, SquareImp> map);


}

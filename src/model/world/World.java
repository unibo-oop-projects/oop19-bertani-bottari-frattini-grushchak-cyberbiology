package model.world;

import java.awt.Dimension;
import java.util.Map;
import java.util.Optional;

import model.direction.DirectionEnum;
import model.entity.*;
import model.entity.cell.*;
import utilities.Pair;

/**
 * 
 * a class that creates the world where the cells lives
 *
 */


public interface World {

    /**
     * 
     * @return height of the world
     */
    public int getWorldHeight ();
    
    /**
     * 
     * @return width of the world
     */
    public int getWorldWidth ();
    
    /**
     * return the map containing all the cells
     */
    public Map <Pair<Integer, Integer>, SquareImp> getMap ();
    
    /**
     * @param x
     * @param y
     * @return the cell in the given position, null if there's no cell
     */
    public Optional <CellStandardImpl> getCell (int x, int y);
    
    /**
     * create a new dead cell in the given position
     * @param x
     * @param y
     */
    public void makeCellDeath (int x, int y);
    
    /**
     * free the square at the given position
     * @param x
     * @param y
     */
    public void removeCell (int x, int y);
    
    /**
     * move the cell in the given direction and update its position
     * if the position is already occupated, method is aborted
     * @param x
     * @param y
     * @param direction
     */
    public void tryMoveCell (int x, int y, DirectionEnum direction);
    
    /**
     * check if there's at least one position free around the cell we want to move
     * @param x
     * @param y
     * @return TRUE if there's at least one position free around the cell, FALSE otherwise
     */
    public boolean isThereFreeSpaceAround (int x, int y);
    
    /**
     * add the child cell of the cell in the position (x, y) in the given direction, 
     * if the position is already taken, it puts the cell in another place around the mother cell
     * @param x
     * @param y
     * @param Cell
     * @param direction
     */
    public void PutCell (int x, int y, Optional <CellStandardImpl> Cell, DirectionEnum direction);
    
    /**
     * 
     * @param x
     * @param y
     * @return the type of the cell in the given position (live or dead)
     */
    public CellTypeNameEnum getType (int x, int y);
        
 }
    
    
    
    


package world;

import java.awt.Dimension;
import java.util.Optional;

import model.direction.DirectionEnum;

/**
 * 
 * a class that creates the world where the cells lives
 *
 */


public interface World {
    
    static final int MAX_MINERAL=80;
    static final int MAX_LIGHT=100;
    
    /**
     * 
     * create the world and the squares with the given dimension 
     * 
     * @param the size of the screen
     */
    public void create (Dimension size);
    
    /**
     * 
     * @return the size of the world
     */
    public Dimension getSize();
    
    /**
     * 
     * @param x
     * @param y
     * @return the cell in the given position, null if there's no cell
     */
    public Optional getCell (int x, int y);
    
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
    public void PutCell (int x, int y, Entity Cell, DirectionEnum direction);
    
    /**
     * 
     * @param x
     * @param y
     * @return the type of the cell in the given position (live or dead)
     */
    public Type getType (int x, int y);
        
 }
    
    
    
    


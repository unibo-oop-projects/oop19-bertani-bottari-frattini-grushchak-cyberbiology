package model.world;

import java.util.Map;
import model.direction.Direction;
import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellTypeNameEnum;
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
    int getWorldHeight ();
    
    /**
     * 
     * @return width of the world
     */
    int getWorldWidth ();
    
    /**
     * return the map containing all the cells
     */
    Map <Pair<Integer, Integer>, SquareImp> getMap ();
    
    /**
     * @param x
     * @param y
     * @return the cell in the given position, null if there's no cell
     */
    Entity getEntity (int x, int y);
    
    /**
     * create a new dead cell in the given position
     * @param x
     * @param y
     */
    void makeCellDeath (int x, int y);
    
    /**
     * 
     * @param x
     * @param y
     * @return the square at the given position
     */
    SquareImp getSquare (int x, int y);
    
    /**
     * free the square at the given position
     * @param x
     * @param y
     */
    void removeCell (int x, int y);
    
    /**
     * move the cell in the given direction and update its position
     * if the position is already occupated, method is aborted
     * @param x
     * @param y
     * @param direction
     */
    void tryMoveCell (int x, int y, Direction direction);
    
    /**
     * check if there's at least one position free around the cell we want to move
     * @param x
     * @param y
     * @return TRUE if there's at least one position free around the cell, FALSE otherwise
     */
    boolean isThereFreeSpaceAround(int x, int y);
    
    /**
     * add the child cell of the cell in the position (x, y) in the given direction, 
     * if the position is already taken, it puts the cell in another place around the mother cell
     * @param x
     * @param y
     * @param cell
     * @param direction
     */

    void putCell(int x, int y, Entity cell, Direction direction);

    
    /**
     * 
     * @param x
     * @param y
     * @return the type of the entity (cell or stone) in the given position (live or dead)
     */
    EntityTypeNameEnum getType (int x, int y);
    
    /** 
     * 
     * @param x
     * @param y
     * @return the cell type of the square in the given position
     * @throws IllegalStateException if in the given position there's a stone or is empty
     */
    CellTypeNameEnum getCellType (int x, int y);
        
 }



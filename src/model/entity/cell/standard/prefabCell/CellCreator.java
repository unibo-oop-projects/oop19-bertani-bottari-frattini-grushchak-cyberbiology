package model.entity.cell.standard.prefabCell;

import model.entity.cell.standard.CellStandard;
import model.properties.cells.CellData;

/**
 * create the first cell to populate the word.
 * 
 * Good luck little cell!!!
 */
public interface CellCreator {
    /**
     * 
     * @param x
     * the x
     * @param y
     * the y
     * @param cellData
     * the cell data of the world
     * @return
     * the new first cell
     */
    CellStandard build(int x, int y, CellData cellData);
}

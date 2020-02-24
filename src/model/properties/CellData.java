package model.properties;

/**
 * 
 * Interface for receiving the global properties of cell.
 *
 */
public interface CellPropertiesPanel {

    /**
     * @return the amount of energy that cell spends making its turn.
     */
    int getCostOfTurn();

    /**
     * @return the number of genes in genome of cell.
     */
    int getGenomeSize();
}

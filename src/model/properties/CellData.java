package model.properties;

import model.genome.decryptor.GeneDecryptor;

/**
 * 
 * Interface for receiving the global properties of cell.
 *
 */
public interface CellData {
    /**
     * 
     * @return genes' decryptor used for read the cell's genome.
     */
    GeneDecryptor getGeneDecryptor();

    /**
     * @return the amount of energy that cell spends making its turn.
     */
    int getCostOfTurn();

    /**
     * @return the number of genes in genome of cell.
     */
    int getGenomeSize();

    /**
     * jfj.
     */
    void bla();
}

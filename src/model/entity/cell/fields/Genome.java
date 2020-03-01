package model.entity.cell.fields;

import model.entity.cell.CellStandard;

/**
 * interface used for gene manipulation.
 *
 */
public interface Genome {
    /**
     * Generate a random int in the genome.
     * @return  a int in the range of gene;
     * 
     */
    int generateRandomGene();

    /**
     * this method change the length of the genome and help with some error.
     * 
     * @param value the change of the length of the genome
     */
    void changeSideLength(int value);

    /**
     * start with the current gene. add 1 to count. refresh if out of bound.
     * @param currentCell
     * the current cell that call the gene.
     */
    void startGene(CellStandard currentCell);
    /**
     * get the gene int of a specific index.
     * 
     * @param index a standard integer (is a circular array)
     * @return the value of the gene
     */
    int getGeneValue(int index);
    /**
     * 
     * @param value the value of the gene
     * @return -1 if there isnt a gene with the value in the genome index of the
     *         first gene with the value in the genome
     */
    int getGeneIndex(int value);
    /**
     * 
     * @param offset a int for the "Jump"
     * @return the value of the gene index
     */
    int getGeneValueWithOffsetAndJump(int offset);
    /**
     * 
     * @param index index of genome
     * @param value value of the gene
     * 
     */
    void setGene(int index, int value);
    /**
     * 
     * @return
     * the size of the genome
     */
    int getSize();
    /**
     * is a standard set.
     * @param index
     * the index of the gene
     * @param gene
     * the new gene
     */
    void mutateGene(int index, int gene);
}

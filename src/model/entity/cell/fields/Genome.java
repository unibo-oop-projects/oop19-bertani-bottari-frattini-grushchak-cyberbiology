package model.entity.cell.fields;

/**
 * interface used for gene manipulation.
 *
 */
public interface Genome {
    /**
     * Generate a random int in the genome.
     * @return 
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
     */
    void startGene();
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

}

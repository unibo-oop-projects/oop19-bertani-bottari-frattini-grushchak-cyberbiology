package model.properties;

/**
 * 
 * Interface for receiving the properties of genes.
 *
 */
public interface GenesData {
    /**
     * @return the amount of energy required for reproduction.
     */
    int getCostOfReproduction();

    /**
     * @return At what depth cells can perform photosynthesis.
     */
    float getSunPenetration();

    /**
     * @return How effective is photosynthesis.
     */
    int getSunEnergy();

    /**
     * @return At what depth cells can absorb minerals.
     */
    float getMineralsDepth();

    /**
     * @return How effective is absorbing of minerals.
     */
    int getMineralsAbsorption();

    /**
     * @return A mutation rate during reproduction.
     */
    float getMutationRate();

    /**
     * @return How much energy a cell receives if it ate a dead cell.
     */
    int getNutritionOfDeadCell();

    /**
     * The number of possible genes.
     * 
     * @return a multiple of 8.
     */
    int getNumberOfGenes();
}

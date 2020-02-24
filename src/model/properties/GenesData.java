package model.properties;

import java.util.ResourceBundle;

/**
 * 
 * Interface for receiving the properties of genes.
 *
 */
public interface GenesPropertiesPanel {
    /**
     * @return the amount of energy required for reproduction.
     */
    int getCostOfReproduction();

    /**
     * At what depth cells can perform photosynthesis.
     * 
     * @return a value in range 0,0 - 1,0.
     */
    float getSunDepth();

    // TO DO range
    /**
     * How effective is photosynthesis.
     * 
     * @return a value in range ...
     */
    int getSunEfficiency();

    /**
     * At what height cells can absorb minerals.
     * 
     * @return a value in range 0,0 - 1,0.
     */
    float getMineralsDepth();

    // TO DO range
    /**
     * How effective is absorbing of minerals.
     * 
     * @return a value in range ...
     */
    int getMineralsEfficency();

    /**
     * A mutation rate during reproduction.
     * 
     * @return a value in range 0,01 - 0,50.
     */
    float getMutationRate();

    /**
     * How much energy a cell receives if it ate a dead cell.
     * 
     * @return a value in range 100 - 500.
     */
    int getNutritionOfDeadCell();

    /**
     * @return current language bundle.
     */
    ResourceBundle getResourseBundle();

    /**
     * @return world height.
     */
    int getWorldHeight();

    /**
     * @return the number of genes in genome of cell.
     */
    int getGenomeSize();

    /**
     * The number of possible genes.
     * 
     * @return a multiple of 8.
     */
    int getNumberOfGenes();
}

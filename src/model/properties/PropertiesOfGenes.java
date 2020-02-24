package model.properties;

import java.util.ResourceBundle;

public interface PropertiesOfGenes {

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
     * The number of possible genes.
     * 
     * @return a multiple of 8.
     */
    int getNumberOfGenes();
    
}

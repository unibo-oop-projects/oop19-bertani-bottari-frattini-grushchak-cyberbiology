package model.properties;

/**
 * 
 * A builder for GenesData class.
 *
 */
public interface GenesDataBuilder {
    /**
     * Minimum of parameters.
     */
    int MIN = 0;
    /**
     * Maximum cost of reproduction of cell.
     */
    int MAX_COST_REPRODUCTION = 500;
    /**
     * Maximum of the sun energy in simulation.
     */
    int MAX_SUN_ENERGY = 15;
    /**
     * Maximum of minerals that can be absorbed by cell.
     */
    int MAX_MINERALS_ABSORPTION = 5;
    /**
     * Maximum of energy that a cell receives if it ate a dead cell.
     */
    int MAX_NUTRITION_OF_DEAD_CELL = 1000;
    /**
     * Number of types of genes must be multiple of this value.
     */
    int GENE_TYPES_MULTIPLE = 8;
    /**
     * Maximum number of different types of genes.
     */
    int MAX_GENE_TYPES = GENE_TYPES_MULTIPLE * 8;
    /**
     * Minimum number of different types of genes.
     */
    int MIN_GENE_TYPES = GENE_TYPES_MULTIPLE * 4;

    /**
     * Maximum depth is 1 (100%).
     */
    float MAX_DEPTH = 1F;
    /**
     * Maximum mutation rate is 1 (100%).
     */
    float MAX_MUTATION_RATE = 1F;
    /**
     * Minimum mutation rate is 5%.
     */
    float MIN_MUTATION_RATE = 0.05F;

    /**
     * 
     * @param cost of reproduction.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than 0 and
     *                                   grater than {@value #MAX_COST_REPRODUCTION}
     */
    GenesDataBuilder setCostOfReproduction(int cost);

    /**
     * At what depth cells can perform photosynthesis.
     * 
     * @param penetration of sun light into water.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than 0 and
     *                                   grater than {@value #MAX_DEPTH}
     */
    GenesDataBuilder setSunPenetration(float penetration);

    /**
     * From this depth cells can absorb minerals.
     * 
     * @param depth of the minerals zone start.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than 0 and
     *                                   greater than {@value #MAX_DEPTH}.
     */
    GenesDataBuilder setMineralsDepth(float depth);

    /**
     * How effective is photosynthesis.
     * 
     * @param energy of sun.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than 0 and
     *                                   greater than {@value #MAX_SUN_ENERGY}.
     */
    GenesDataBuilder setSunEnergy(int energy);

    /**
     * How effective is absorbing of minerals.
     * 
     * @param absorption is maximum of minerals that cell can receive in one turn.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than 0 and
     *                                   greater than
     *                                   {@value #MAX_MINERALS_ABSORPTION}.
     */
    GenesDataBuilder setMineralsAbsorption(int absorption);

    /**
     * A mutation rate during reproduction.
     * 
     * @param rate of mutation.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than
     *                                   {@value #MIN_MUTATION_RATE} and greater
     *                                   than {@value #MAX_MUTATION_RATE}.
     */
    GenesDataBuilder setMutationRate(float rate);

    /**
     * How much energy a cell receives if it ate a dead cell.
     * 
     * @param nutrition of a dead cell.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than 0 and
     *                                   greater than
     *                                   {@value #MAX_NUTRITION_OF_DEAD_CELL}
     */
    GenesDataBuilder setNutritionOfDeadCell(int nutrition);

    /**
     * The number of possible genes.
     * 
     * @param number of genes.
     * @return builder.
     * @throws IlleagalArgumentException if the passed param is less than
     *                                   {@value #MIN_GENE_TYPES}, greater than
     *                                   {@value #MAX_GENE_TYPES},
     */
    GenesDataBuilder setNumberOfGenes(int number);

    /**
     * @return completed {@link GenesData} class.
     */
    GenesData build();

}

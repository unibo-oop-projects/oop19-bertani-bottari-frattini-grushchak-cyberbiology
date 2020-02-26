package model.properties.defaultdata;

/**
 * 
 * Enum with the possible range and a default value of genes data.
 *
 */
public enum GenesDefaultDataEnum implements DefaultDataEnum {

    /**
     * Contains the minimum, maximum and default cost of cellular reproduction.
     */
    REPRODUCTION_COST(MIN, 500, 200),
    /**
     * Contains the minimum, maximum and default sun energy in simulation.
     */
    SUN_ENERGY(MIN, 15, 8),
    /**
     * Contains the minimum, maximum and default value of minerals that can be
     * absorbed by cell in one turn.
     */
    MINERALS_ABSORPTION(MIN, 5, 3),
    /**
     * Contains the minimum, maximum and default number of energy that a cell
     * receives if it ate a dead cell.
     */
    NUTRITION_OF_DEAD_CELL(MIN, 1000, 300),
    /**
     * Contains the minimum, maximum and default sun depth that define the first n%
     * of lines of world with possibility to photosynthesis.
     */
    SUN_PENETRATION(MIN, 100, 60),
    /**
     * Contains the minimum, maximum and default minerals depth that define the last
     * n% of lines of world with possibility to photosynthesis.
     */
    MINERALS_DEPTH(MIN, 100, 50),
    /**
     * Contains the minimum, maximum and default mutation rate.
     */
    MUTATION_RATE(5, 100, 25),
    /**
     * Contains the minimum, maximum and default number of different types of genes.
     */
    NUMBER_GENE_TYPES(GenesDefaultDataEnum.GENE_TYPES_MULTIPLE * 4, 
                      GenesDefaultDataEnum.GENE_TYPES_MULTIPLE * 8,
                      GenesDefaultDataEnum.GENE_TYPES_MULTIPLE * 6);

    /**
     * The number of types of genes must be multiple of this value.
     */
    public static final int GENE_TYPES_MULTIPLE = 8;

    private final int min;
    private final int max;
    private final int defaultValue;

    GenesDefaultDataEnum(final int min, final int max, final int defaultValue) {
        this.min = min;
        this.max = max;
        this.defaultValue = defaultValue;
    }

    @Override
    public int getMinimumValue() {
        return this.min;
    }

    @Override
    public int getMaximumValue() {
        return this.max;
    }

    @Override
    public int getDafaultValue() {
        return this.defaultValue;
    }

}

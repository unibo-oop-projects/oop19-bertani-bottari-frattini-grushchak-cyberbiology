package model.properties.defaultdata;

/**
 * 
 * Every enum contains a container with limits and default value of different utilities utilized by genes.
 *
 */
public enum GenesDefaultDataEnum implements DefaultDataEnum {
    /**
     * Contains the minimum, maximum and default cost of cellular reproduction.
     */
    REPRODUCTION_COST(new DefaultDataContainerImpl(0, 500, 100)),
    /**
     * Contains the minimum, maximum and default sun energy in simulation.
     */
    SUN_ENERGY(new DefaultDataContainerImpl(0, 15, 14)),
    /**
     * Contains the minimum, maximum and default value of minerals that can be
     * absorbed by cell in one turn.
     */
    MINERALS_ABSORPTION(new DefaultDataContainerImpl(0, 5, 3)),
    /**
     * Contains the minimum, maximum and default number of energy that a cell
     * receives if it ate a dead cell.
     */
    NUTRITION_OF_DEAD_CELL(new DefaultDataContainerImpl(0, 1000, 300)),
    /**
     * Contains the minimum, maximum and default sun depth that define the first n%
     * of lines of world with possibility to photosynthesis.
     */
    SUN_PENETRATION(new DefaultDataContainerImpl(0, 100, 60)),
    /**
     * Contains the minimum, maximum and default minerals depth that define the last
     * n% of lines of world with possibility to photosynthesis.
     */
    MINERALS_DEPTH(new DefaultDataContainerImpl(0, 100, 50)),
    /**
     * Contains the minimum, maximum and default mutation rate.
     */
    MUTATION_RATE(new DefaultDataContainerImpl(5, 100, 25));

    private final DefaultDataContainer data;

    GenesDefaultDataEnum(final DefaultDataContainer data) {
        this.data = data;
    }

    @Override
    public DefaultDataContainer getData() {
        return this.data;
    }

}

package model.properties.defaultdata;

/**
 * 
 * Every enum contains a container with limits and default value of different utilities utilized by cells.
 *
 */
public enum CellsDefaultDataEnum implements DefaultDataEnum {
    /**
     *  Contains integer values of the minimum, maximum and default number of the maximum cell energy.
     */
    MAX_CELL_ENERGY(new DefaultDataContainerImpl<Integer>(100, 5000, 1000)),
    /**
     *  Contains integer values of the minimum, maximum and default number of the maximum minerals that can be contained into cell.
     */
    MAX_CELL_MINERALS(new DefaultDataContainerImpl<Integer>(100, 5000, 1000)),
    /**
     * Contains integer values of the minimum, maximum and default number of the energy that must be spend by cell every turn.
     */
    TURN_COST(new DefaultDataContainerImpl<Integer>(0, 3, 1)),
    /**
     * Contains integer values of the minimum, maximum and default number of the maximum age of cells.
     */
    MAX_AGE(new DefaultDataContainerImpl<Integer>(500, 10000, 3000)),
    /**
     * Contains integer values of the minimum, maximum and default number of the initial cell genome size.
     */
    GENOME_SIZE(new DefaultDataContainerImpl<Integer>(5, 30, 20)),
    /**
     * Contains integer values of the minimum, maximum and default number of the different types of genes.
     */
    NUMBER_OF_GENES(new DefaultDataContainerImpl<Integer>(CellsDefaultDataEnum.NUMBER_GENES_MULTIPLE * 4, 
                                                    CellsDefaultDataEnum.NUMBER_GENES_MULTIPLE * 8,
                                                    CellsDefaultDataEnum.NUMBER_GENES_MULTIPLE * 5));

    /**
     * The number of types of genes must be multiple of this value.
     */
    public static final int NUMBER_GENES_MULTIPLE = 8;

    private final DefaultDataContainer<? extends Number> data;

    CellsDefaultDataEnum(final DefaultDataContainer<? extends Number> data) {
        this.data = data;
    }

    @Override
    public DefaultDataContainer<? extends Number> getData() {
        return this.data;
    }
}

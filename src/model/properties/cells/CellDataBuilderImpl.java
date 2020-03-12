package model.properties.cells;

import model.genome.decryptor.GeneDecryptor;
import model.genome.factory.GenesFactory;
import model.genome.factory.GenesTable;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.DefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;

/**
 * 
 * A builder for an {@link CellData}. Can create only a single instance.
 *
 */
public class CellDataBuilderImpl implements CellDataBuilder {
    private final GeneDecryptor geneDecryptor;
    private final GenesTable genesTable; 
    private int turnCost;
    private int genomeSize;
    private int maxEnergy;
    private int maxMinerals;
    private int maxAge;
    private int numberOfGenes;

    private boolean isBuild;

    /**
     * @param decryptor used for read the cell's genome.
     * @param genesTable that can create the different genes.
     */
    public CellDataBuilderImpl(final GeneDecryptor decryptor, final GenesTable genesTable) {
        this.geneDecryptor = decryptor;
        this.genesTable = genesTable;

        this.turnCost = CellsDefaultDataEnum.TURN_COST.getData().getDafaultValue();
        this.genomeSize = CellsDefaultDataEnum.GENOME_SIZE.getData().getDafaultValue();
        this.maxEnergy = CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue();
        this.maxMinerals = CellsDefaultDataEnum.MAX_CELL_MINERALS.getData().getDafaultValue();
        this.maxAge = CellsDefaultDataEnum.MAX_AGE.getData().getDafaultValue();
        this.numberOfGenes = CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue();
    }

    private void controlIsBuilt() {
        if (this.isBuild) {
            throw new IllegalStateException("This builder has already built");
        }
    }

    private void checkLimits(final int value, final DefaultDataEnum defaultData) {
        check(value < defaultData.getData().getMinimumValue() || value > defaultData.getData().getMaximumValue());
    }

    private void check(final boolean bool) {
        if (bool) {
            throw new IllegalArgumentException("The parameter is out of limits");
        }
    }

    @Override
    public final CellDataBuilder setTurnCost(final int cost) {
        controlIsBuilt();
        checkLimits(cost, CellsDefaultDataEnum.TURN_COST);
        this.turnCost = cost;
        return this;
    }

    @Override
    public final CellDataBuilder setGenomeSize(final int size) {
        controlIsBuilt();
        checkLimits(size, CellsDefaultDataEnum.GENOME_SIZE);
        this.genomeSize = size;
        return this;
    }

    @Override
    public final CellDataBuilder setMaxEnergy(final int maxEnergy) {
        controlIsBuilt();
        checkLimits(maxEnergy, CellsDefaultDataEnum.MAX_CELL_ENERGY);
        this.maxEnergy = maxEnergy;
        return this;
    }

    @Override
    public final CellDataBuilder setMaxMinerals(final int maxMinerals) {
        controlIsBuilt();
        checkLimits(maxMinerals, CellsDefaultDataEnum.MAX_CELL_MINERALS);
        this.maxMinerals = maxMinerals;
        return this;
    }

    @Override
    public final CellDataBuilder setMaxAge(final int maxAge) {
        controlIsBuilt();
        checkLimits(maxAge, CellsDefaultDataEnum.MAX_AGE);
        this.maxAge = maxAge;
        return this;
    }

    @Override
    public final CellDataBuilder setNumberOfGenes(final int number) {
        controlIsBuilt();
        final DefaultDataEnum enu = GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL;
        check(number < enu.getData().getMinimumValue() 
                || number > enu.getData().getMaximumValue()
                || number % CellsDefaultDataEnum.GENE_TYPES_MULTIPLE != 0);
        this.numberOfGenes = number;
        return this;
    }

    @Override
    public final CellData build() {
        controlIsBuilt();
        this.isBuild = true;

        return new CellData() {

            @Override
            public GeneDecryptor getGeneDecryptor() {
                return geneDecryptor;
            }

            @Override
            public int getTurnCost() {
                return turnCost;
            }

            @Override
            public int getGenomeSize() {
                return genomeSize;
            }

            @Override
            public int getMaxEnergy() {
                return maxEnergy;
            }

            @Override
            public int getMaxMinerals() {
                return maxMinerals;
            }

            @Override
            public int getMaxAge() {
                return maxAge;
            }

            @Override
            public int getNumberOfGenes() {
                return numberOfGenes;
            }

            @Override
            public GenesTable getGenesTable() {
                return genesTable;
            }

        };
    }

}

package model.properties.cells;

import model.genome.decryptor.GeneDecryptor;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.DefaultDataEnum;

/**
 * 
 * A builder for an {@link CellData}. Can create only a single instance.
 *
 */
public class CellDataBuilderImpl implements CellDataBuilder {
    private final GeneDecryptor geneDecryptor;
    private int turnCost;
    private int genomeSize;
    private int maxEnergy;
    private int maxMinerals;
    private int maxAge;

    private boolean isBuild;

    /**
     * 
     * @param decryptor used for read the cell's genome.
     */
    public CellDataBuilderImpl(final GeneDecryptor decryptor) {
        this.geneDecryptor = decryptor;
        this.turnCost = CellsDefaultDataEnum.TURN_COST.getData().getDafaultValue();
        this.genomeSize = CellsDefaultDataEnum.GENOME_SIZE.getData().getDafaultValue();
        this.maxEnergy = CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue();
        this.maxMinerals = CellsDefaultDataEnum.MAX_CELL_MINERALS.getData().getDafaultValue();
        this.maxAge = CellsDefaultDataEnum.MAX_AGE.getData().getDafaultValue();
    }

    private void checkLimits(final int value, final DefaultDataEnum defaultData) {
        if (value < defaultData.getData().getMinimumValue() || value > defaultData.getData().getMaximumValue()) {
            throw new IllegalArgumentException("The parameter " + String.valueOf(value) + " is out of limits");
        }
    }

    private void controlIsBuilt() {
        if (this.isBuild) {
            throw new IllegalStateException("This builder has already built");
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

        };
    }

}

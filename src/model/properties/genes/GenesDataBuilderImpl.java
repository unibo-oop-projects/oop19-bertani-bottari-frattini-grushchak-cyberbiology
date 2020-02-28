package model.properties.genes;

import model.properties.defaultdata.DefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.world.World;

/**
 * 
 * A builder for an {@link GenesData}. Can create only a single instance.
 *
 */
public class GenesDataBuilderImpl implements GenesDataBuilder {
    private final World world;
    private int reproductionCost;
    private int sunEnergy;
    private int mineralsAbsorption;
    private int nutritionOfDeadCell;
    private int numberOfGenes;
    private int sunPenetration;
    private int mineralsDepth;
    private int mutationRate;

    private boolean isBuild;

    public GenesDataBuilderImpl(World world) {
        this.world = world;
        
        this.reproductionCost = GenesDefaultDataEnum.REPRODUCTION_COST.getData().getDafaultValue();
        this.sunEnergy = GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue();
        this.mineralsAbsorption = GenesDefaultDataEnum.MINERALS_ABSORPTION.getData().getDafaultValue();
        this.nutritionOfDeadCell = GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL.getData().getDafaultValue();
        this.numberOfGenes = GenesDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue();
        this.sunPenetration = GenesDefaultDataEnum.SUN_PENETRATION.getData().getDafaultValue();
        this.mineralsDepth = GenesDefaultDataEnum.MINERALS_DEPTH.getData().getDafaultValue();
        this.mutationRate = GenesDefaultDataEnum.MUTATION_RATE.getData().getDafaultValue();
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
    public final GenesDataBuilder setReproductionCost(final int cost) {
        controlIsBuilt();
        checkLimits(cost, GenesDefaultDataEnum.REPRODUCTION_COST);
        this.reproductionCost = cost;
        return this;
    }

    @Override
    public final GenesDataBuilder setSunPenetration(final int penetration) {
        controlIsBuilt();
        checkLimits(penetration, GenesDefaultDataEnum.SUN_PENETRATION);
        this.sunPenetration = penetration;
        return this;
    }

    @Override
    public final GenesDataBuilder setMineralsDepth(final int depth) {
        controlIsBuilt();
        checkLimits(depth, GenesDefaultDataEnum.MINERALS_DEPTH);
        this.mineralsDepth = depth;
        return this;
    }

    @Override
    public final GenesDataBuilder setSunEnergy(final int energy) {
        controlIsBuilt();
        checkLimits(energy, GenesDefaultDataEnum.SUN_ENERGY);
        this.sunEnergy = energy;
        return this;
    }

    @Override
    public final GenesDataBuilder setMineralsAbsorption(final int absorption) {
        controlIsBuilt();
        checkLimits(absorption, GenesDefaultDataEnum.MINERALS_ABSORPTION);
        this.mineralsAbsorption = absorption;
        return this;
    }

    @Override
    public final GenesDataBuilder setMutationRate(final int rate) {
        controlIsBuilt();
        checkLimits(rate, GenesDefaultDataEnum.MUTATION_RATE);
        this.mutationRate = rate;
        return this;
    }

    @Override
    public final GenesDataBuilder setNutritionOfDeadCell(final int nutrition) {
        controlIsBuilt();
        checkLimits(nutrition, GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL);
        this.nutritionOfDeadCell = nutrition;
        return this;
    }

    @Override
    public final GenesDataBuilder setNumberOfGenes(final int number) {
        controlIsBuilt();
        DefaultDataEnum enu = GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL;
        check(number < enu.getData().getMinimumValue() 
                || number > enu.getData().getMaximumValue()
                || number % GenesDefaultDataEnum.GENE_TYPES_MULTIPLE != 0);
        this.numberOfGenes = number;
        return this;
    }

    @Override
    public final GenesData build() {
        controlIsBuilt();
        this.isBuild = true;
        return new GenesData() {

            @Override
            public World getWorld() {
                return world;
            }

            @Override
            public int getReproductionCost() {
                return reproductionCost;
            }

            @Override
            public int getSunPenetration() {
                return sunPenetration;
            }

            @Override
            public int getSunEnergy() {
                return sunEnergy;
            }

            @Override
            public int getMineralsDepth() {
                return mineralsDepth;
            }

            @Override
            public int getMineralsAbsorption() {
                return mineralsAbsorption;
            }

            @Override
            public int getMutationRate() {
                return mutationRate;
            }

            @Override
            public int getNutritionOfDeadCell() {
                return nutritionOfDeadCell;
            }

            @Override
            public int getNumberOfGenes() {
                return numberOfGenes;
            }

        };
    }

}

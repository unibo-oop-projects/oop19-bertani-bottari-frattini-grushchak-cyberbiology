
package model.properties.genes;

import model.properties.defaultdata.DefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;

/**
 * 
 * A class with dates used by genes.
 *
 */
public final class GenesDataImpl implements GenesData {

    private final int reproductionCost;
    private final int sunEnergy;
    private final int mineralsAbsorption;
    private final int nutritionOfDeadCell;
    private final int numberOfGenes;
    private final int sunPenetration;
    private final int mineralsDepth;
    private final int mutationRate;

    private GenesDataImpl(final GenesDataBuilderImpl builder) {
        this.reproductionCost = builder.reproductionCost;
        this.sunEnergy = builder.sunEnergy;
        this.mineralsAbsorption = builder.mineralsAbsorption;
        this.nutritionOfDeadCell = builder.nutritionOfDeadCell;
        this.numberOfGenes = builder.numberOfGenes;
        this.sunPenetration = builder.sunPenetration;
        this.mineralsDepth = builder.mineralsDepth;
        this.mutationRate = builder.mutationRate;
    }

    @Override
    public int getReproductionCost() {
        return this.reproductionCost;
    }

    @Override
    public int getSunPenetration() {
        return this.sunPenetration;
    }

    @Override
    public int getSunEnergy() {
        return this.sunEnergy;
    }

    @Override
    public int getMineralsDepth() {
        return this.mineralsDepth;
    }

    @Override
    public int getMineralsAbsorption() {
        return this.mineralsAbsorption;
    }

    @Override
    public int getMutationRate() {
        return this.mutationRate;
    }

    @Override
    public int getNutritionOfDeadCell() {
        return this.nutritionOfDeadCell;
    }

    @Override
    public int getNumberOfGenes() {
        return this.numberOfGenes;
    }

    /**
     * A builder for create immutable GenesData class.
     */
    public static class GenesDataBuilderImpl implements GenesDataBuilder {
        private int reproductionCost = GenesDefaultDataEnum.REPRODUCTION_COST.getData().getDafaultValue();
        private int sunEnergy = GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue();
        private int mineralsAbsorption = GenesDefaultDataEnum.MINERALS_ABSORPTION.getData().getDafaultValue();
        private int nutritionOfDeadCell = GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL.getData().getDafaultValue();
        private int numberOfGenes = GenesDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue();
        private int sunPenetration = GenesDefaultDataEnum.SUN_PENETRATION.getData().getDafaultValue();
        private int mineralsDepth = GenesDefaultDataEnum.MINERALS_DEPTH.getData().getDafaultValue();
        private int mutationRate = GenesDefaultDataEnum.MUTATION_RATE.getData().getDafaultValue();

        @Override
        public final GenesDataBuilder setReproductionCost(final int cost) {
            checkLimits(cost, GenesDefaultDataEnum.REPRODUCTION_COST);
            this.reproductionCost = cost;
            return this;
        }

        @Override
        public final GenesDataBuilder setSunPenetration(final int penetration) {
            checkLimits(penetration, GenesDefaultDataEnum.SUN_PENETRATION);
            this.sunPenetration = penetration;
            return this;
        }

        @Override
        public final GenesDataBuilder setMineralsDepth(final int depth) {
            checkLimits(depth, GenesDefaultDataEnum.MINERALS_DEPTH);
            this.mineralsDepth = depth;
            return this;
        }

        @Override
        public final GenesDataBuilder setSunEnergy(final int energy) {
            checkLimits(energy, GenesDefaultDataEnum.SUN_ENERGY);
            this.sunEnergy = energy;
            return this;
        }

        @Override
        public final GenesDataBuilder setMineralsAbsorption(final int absorption) {
            checkLimits(absorption, GenesDefaultDataEnum.MINERALS_ABSORPTION);
            this.mineralsAbsorption = absorption;
            return this;
        }

        @Override
        public final GenesDataBuilder setMutationRate(final int rate) {
            checkLimits(rate, GenesDefaultDataEnum.MUTATION_RATE);
            this.mutationRate = rate;
            return this;
        }

        @Override
        public final GenesDataBuilder setNutritionOfDeadCell(final int nutrition) {
            checkLimits(nutrition, GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL);
            this.nutritionOfDeadCell = nutrition;
            return this;
        }

        @Override
        public final GenesDataBuilder setNumberOfGenes(final int number) {
            DefaultDataEnum enu = GenesDefaultDataEnum.NUTRITION_OF_DEAD_CELL;
            check(number < enu.getData().getMinimumValue() || number > enu.getData().getMaximumValue() 
                    || number % GenesDefaultDataEnum.GENE_TYPES_MULTIPLE != 0);
            this.numberOfGenes = number;
            return this;
        }

        @Override
        public final GenesData build() {
            return new GenesDataImpl(this);
        }

        private void checkLimits(final int value, final DefaultDataEnum defaultData) {
            check(value < defaultData.getData().getMinimumValue() || value > defaultData.getData().getMaximumValue());
        }

        private void check(final boolean bool) {
            if (bool) {
                throw new IllegalArgumentException();
            }
        }
    }

}

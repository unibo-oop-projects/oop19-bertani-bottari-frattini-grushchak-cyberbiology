package model.properties;

/**
 * 
 * A class with dates used by genes.
 *
 */
public final class GenesDataImpl implements GenesData {

    private final int costOfReproduction;
    private final int sunEnergy;
    private final int mineralsAbsorption;
    private final int nutritionOfDeadCell;
    private final int numberOfGenes;
    private final float sunPenetration;
    private final float mineralsDepth;
    private final float mutationRate;

    private GenesDataImpl(final GenesDataBuilderImpl builder) {
        this.costOfReproduction = builder.costOfReproduction;
        this.sunEnergy = builder.sunEnergy;
        this.mineralsAbsorption = builder.mineralsAbsorption;
        this.nutritionOfDeadCell = builder.nutritionOfDeadCell;
        this.numberOfGenes = builder.numberOfGenes;
        this.sunPenetration = builder.sunPenetration;
        this.mineralsDepth = builder.mineralsDepth;
        this.mutationRate = builder.mutationRate;
    }

    @Override
    public int getCostOfReproduction() {
        return this.costOfReproduction;
    }

    @Override
    public float getSunPenetration() {
        return this.sunPenetration;
    }

    @Override
    public int getSunEnergy() {
        return this.sunEnergy;
    }

    @Override
    public float getMineralsDepth() {
        return this.mineralsDepth;
    }

    @Override
    public int getMineralsAbsorption() {
        return this.mineralsAbsorption;
    }

    @Override
    public float getMutationRate() {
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
        private int costOfReproduction;
        private int sunEnergy;
        private int mineralsAbsorption;
        private int nutritionOfDeadCell;
        private int numberOfGenes;
        private float sunPenetration;
        private float mineralsDepth;
        private float mutationRate;

        @Override
        public final GenesDataBuilder setCostOfReproduction(final int cost) {
            check(cost < MIN || cost > MAX_COST_REPRODUCTION);
            this.costOfReproduction = cost;
            return this;
        }

        @Override
        public final GenesDataBuilder setSunPenetration(final float penetration) {
            check(penetration < MIN || penetration > MAX_DEPTH);
            this.sunPenetration = penetration;
            return this;
        }

        @Override
        public final GenesDataBuilder setMineralsDepth(final float depth) {
            check(depth < MIN || depth > MAX_DEPTH);
            this.mineralsDepth = depth;
            return this;
        }

        @Override
        public final GenesDataBuilder setSunEnergy(final int energy) {
            check(energy < MIN || energy > MAX_SUN_ENERGY);
            this.sunEnergy = energy;
            return this;
        }

        @Override
        public final GenesDataBuilder setMineralsAbsorption(final int absorption) {
            check(absorption < MIN || absorption > MAX_MINERALS_ABSORPTION);
            this.mineralsAbsorption = absorption;
            return this;
        }

        @Override
        public final GenesDataBuilder setMutationRate(final float rate) {
            check(rate < MIN_MUTATION_RATE || rate > MAX_MUTATION_RATE);
            this.mutationRate = rate;
            return this;
        }

        @Override
        public final GenesDataBuilder setNutritionOfDeadCell(final int nutrition) {
            check(nutrition < MIN || nutrition > MAX_NUTRITION_OF_DEAD_CELL);
            this.nutritionOfDeadCell = nutrition;
            return this;
        }

        @Override
        public final GenesDataBuilder setNumberOfGenes(final int number) {
            check(number < MIN_GENE_TYPES || number > MAX_GENE_TYPES || number % GENE_TYPES_MULTIPLE != 0);
            this.numberOfGenes = number;
            return this;
        }

        @Override
        public final GenesData build() {
            return new GenesDataImpl(this);
        }

        private void check(final boolean bool) {
            if (bool) {
                throw new IllegalArgumentException();
            }
        }
    }

}

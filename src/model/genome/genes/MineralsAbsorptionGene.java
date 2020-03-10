package model.genome.genes;

import java.util.function.Function;

import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;

/**
 * The minerals absorption gene give to a cell energy if it is in the minerals depth zone.
 */
public class MineralsAbsorptionGene extends AbstractGeneDescription {
    private final int mineralsAbsorption;
    private final int worldHeight;
    private final float mineralsDepth;

    /**
     * @param interpreter transform the description key in correct description.
     * @param worldHeight  How effective is absorbing of minerals.
     * @param mineralsAbsorption how effective is absorbing of minerals.
     * @param mineralsDepth at what depth cells can start absorb minerals.
     */
    public MineralsAbsorptionGene(final Function<String, String> interpreter,
                                    final int worldHeight,
                                    final int mineralsAbsorption,
                                    final int mineralsDepth) {
        super(() -> interpreter.apply("Mineral absorption"));

        this.mineralsAbsorption = mineralsAbsorption;
        this.worldHeight = worldHeight;
        this.mineralsDepth = (float) mineralsDepth / 100;
    }

    @Override
    public final void launch(final CellStandard cell) {
        final float depth = cell.getY() / this.worldHeight;
        if (depth  >= this.mineralsDepth) {
            final float relativeDepth = (1 - depth) / (1 - this.mineralsDepth);
            final int energy = Math.round(relativeDepth * this.mineralsAbsorption);
            cell.incrementEnergy(energy, EnergyTypeEnum.CONVERTING_MINERAL);
        }
    }

}

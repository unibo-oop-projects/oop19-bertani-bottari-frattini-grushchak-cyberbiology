package model.genome.genes.externals;

import java.util.function.Function;

import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
import model.genome.genes.steps.GenomeStepEnum;
import model.world.World;

/**
 * 
 * If around of cell are not free space, effectuate a genome jump.
 *
 */
public class ControlSpaceAroundGene extends AbstractGeneDescription {
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world the current world of simulation.
     */
    public ControlSpaceAroundGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Control space around"));
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
        if (!world.isThereFreeSpaceAround(cell.getX(), cell.getY())) {
            cell.getGeneValueWithOffsetAndJump(GenomeStepEnum.ONE.getStep());
        }
    }

}

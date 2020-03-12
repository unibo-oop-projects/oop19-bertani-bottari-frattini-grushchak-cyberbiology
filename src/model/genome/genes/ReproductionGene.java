package model.genome.genes;

import java.util.function.Function;

import model.entity.cell.standard.CellStandard;
import model.world.World;

/**
 * 
 * Create new cell and put it in world.
 *
 */
public class ReproductionGene extends AbstractGeneDescription {
    private final World world;

    /**
     * @param interpreter
     * @param world
     */
    public ReproductionGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Reproduction"));
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
        // TODO Auto-generated method stub
        to.do

    }

}

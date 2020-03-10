package model.genome.genes;

import java.util.function.Function;

import model.entity.cell.standard.CellStandard;
import model.world.World;

/**
 * 
 * A cell attack another cell in its direction.
 *
 */
public class AttackAllGene extends AbstractGeneDescription {
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world the current world of simulation.
     */
    public AttackAllGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Attack all"));
        this.world = world;
    }

    @Override
    public final void launch(CellStandard cell) {
        throw new UnsupportedOperationException();
        TO DO.
    }

}

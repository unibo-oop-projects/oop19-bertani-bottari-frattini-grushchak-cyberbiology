package model.genome.genes.externals;

import java.util.function.Function;

import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
import model.world.World;

/**
 * 
 * Death gene orders to the world to replace the cell with a dead cell.
 *
 */
public class DeathGene extends AbstractExternalGene {
    /**
     * @param interpreter transform the description key in correct description.
     * @param world  the current world of simulation.
     */
    public DeathGene(final Function<String, String> interpreter, final  World world) {
        super(() -> interpreter.apply("Death"), world);
    }

    @Override
    public final void launch(final CellStandard cell) {
        getWorld().makeCellDeath(cell.getX(), cell.getY());
    }
}

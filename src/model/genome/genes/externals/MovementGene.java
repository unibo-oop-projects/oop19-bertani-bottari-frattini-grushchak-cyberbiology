package model.genome.genes.externals;

import java.util.function.Function;

import model.entity.cell.CellStandard;
import model.world.World;

/**
 * 
 * The movement gene tries to move a cell in its direction.
 *
 */
public class MovementGene extends AbstractExternalGene {
    /**
     * @param interpreter transform the description key in correct description.
     * @param world the current world of simulation.
     */
    public MovementGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Movement"), world);
    }

    @Override
    public final void launch(final CellStandard cell) {
        getWorld().tryMoveCell(cell.getX(), cell.getY(), cell.getDirection());
    }

}

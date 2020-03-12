package model.genome.genes.externals;

import java.util.function.Function;

<<<<<<< HEAD:src/model/genome/genes/externals/MovementGene.java
import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
=======
import model.entity.cell.standard.CellStandard;
>>>>>>> Cells:src/model/genome/genes/MovementGene.java
import model.world.World;

/**
 * 
 * The movement gene tries to move a cell in its direction.
 *
 */
public class MovementGene extends AbstractGeneDescription {
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world the current world of simulation.
     */
    public MovementGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Movement"));
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
        world.tryMoveCell(cell.getX(), cell.getY(), cell.getDirection());
    }

}

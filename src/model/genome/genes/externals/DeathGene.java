package model.genome.genes.externals;

import java.util.function.Function;

<<<<<<< HEAD:src/model/genome/genes/externals/DeathGene.java
import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
=======
import model.entity.cell.standard.CellStandard;
>>>>>>> Cells:src/model/genome/genes/DeathGene.java
import model.world.World;

/**
 * 
 * Death gene orders to the world to replace the cell with a dead cell.
 *
 */
public class DeathGene extends AbstractGeneDescription {
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world  the current world of simulation.
     */
    public DeathGene(final Function<String, String> interpreter, final  World world) {
        super(() -> interpreter.apply("Death"));
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
        world.makeCellDeath(cell.getX(), cell.getY());
    }
}

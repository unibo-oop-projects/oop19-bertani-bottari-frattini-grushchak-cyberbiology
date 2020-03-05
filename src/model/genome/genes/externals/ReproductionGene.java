package model.genome.genes.externals;

import java.util.function.Function;

import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
import model.genome.genes.Gene;
import model.world.World;

/**
 * 
 * Create new cell and put it in world.
 *
 */
public class ReproductionGene extends AbstractGeneDescription {
    private final World world;
    private final Gene mutationGene;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world of current simulation.
     * @param mutationGene a gene that can mutate a cell.
     */
    public ReproductionGene(final Function<String, String> interpreter, final World world, final Gene mutationGene) {
        super(() -> interpreter.apply("Reproduction"));
        this.world = world;
        this.mutationGene = mutationGene;
    }

    @Override
    public final void launch(final CellStandard cell) {
        if (world.isThereFreeSpaceAround(cell.getX(), cell.getY())) {
            final CellStandard child = cell.makeChild();
            this.mutationGene.launch(child);
            world.PutCell(cell.getX(), cell.getY(), child, cell.getDirection());
        }

    }

}

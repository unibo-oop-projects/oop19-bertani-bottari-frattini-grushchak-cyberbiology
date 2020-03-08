package model.genome.genes.externals;

import java.util.function.Function;

import model.entity.cell.CellStandard;
import model.genome.genes.Gene;
import model.world.World;

/**
 * 
 * Create new cell and put it in world.
 *
 */
public class ReproductionGene extends AbstractExternalGene {
    private final Gene mutationGene;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world of current simulation.
     * @param mutationGene a gene that can mutate a cell.
     */
    public ReproductionGene(final Function<String, String> interpreter, final World world, final Gene mutationGene) {
        super(() -> interpreter.apply("Reproduction"), world);
        this.mutationGene = mutationGene;
    }

    @Override
    public final void launch(final CellStandard cell) {
        if (getWorld().isThereFreeSpaceAround(cell.getX(), cell.getY())) {
            final CellStandard child = cell.makeChild();
            this.mutationGene.launch(child);
            getWorld().PutCell(cell.getX(), cell.getY(), child, cell.getDirection());
        }
    }

}

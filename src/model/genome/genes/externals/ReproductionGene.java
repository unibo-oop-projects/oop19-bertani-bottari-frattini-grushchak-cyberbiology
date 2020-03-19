package model.genome.genes.externals;


import java.util.Random;

import model.direction.DirectionDecryptor;
import model.entity.cell.standard.CellStandard;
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
     * @param world of current simulation.
     * @param mutationGene a gene that can mutate a cell.
     */
    public ReproductionGene(final World world, final Gene mutationGene) {
        super(world);
        this.mutationGene = mutationGene;
    }

    @Override
    public final void launch(final CellStandard cell) {
        if (getWorld().isThereFreeSpaceAround(cell.getX(), cell.getY())) {
            final CellStandard child = cell.makeChild();
            this.mutationGene.launch(child);
            
            getWorld().putChild(cell.getX(), cell.getY(), child, DirectionDecryptor.getDirection(new Random().nextInt(100)));
        }
    }

    @Override
    public final String getDescription() {
        return "Reproduction";
    }

}

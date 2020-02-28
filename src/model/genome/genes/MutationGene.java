package model.genome.genes;

import java.util.Random;

import model.entity.cell.CellStandard;
import model.properties.genes.GenesData;
/**
 * 
 * Mutation gene in some cases changes one gene in genome of cell.
 *
 */
public class MutationGene implements Gene {
    private final GenesData properties;
    private final Random rand = new Random();

    /**
     * 
     * @param properties The global properties of genes.
     */
    public MutationGene(final GenesData properties) {
        this.properties = properties;
    }

    @Override
    public final void launch(final CellStandard cell) {
        if (Math.random() < properties.getMutationRate()) {
           // final int postion = rand.nextInt(cell.genomesize());
            final int newGene = rand.nextInt(properties.getNumberOfGenes());
            // cell.getGenome().set(position, newGene));
        }
    }

    @Override
    public final String getDescription() {
        return null;//properties.getResourseBundle().getString("Mutation");
    }

}

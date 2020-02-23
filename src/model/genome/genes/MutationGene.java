package model.genome.genes;

import java.util.Random;

import model.cell.Cell;
import model.properties.GenesPropertiesPanel;
/**
 * 
 * Implementation of Mutation gene.
 *
 */
public class MutationGene implements Gene {
    private final GenesPropertiesPanel properties;
    private final Random rand = new Random();

    /**
     * 
     * @param properties The global properties of genes.
     */
    public MutationGene(final GenesPropertiesPanel properties) {
        this.properties = properties;
    }

    @Override
    public final void launch(final Cell cell) {
        if (Math.random() < properties.getMutationRate()) {
            int postion = rand.nextInt(properties.getGenomeSize());
            int newGene = rand.nextInt(properties.getNumberOfGenes());
            // cell.getGenome().set(position, newGene));
        }
    }

    @Override
    public final String getDescription() {
        return properties.getResourseBundle().getString("Mutation");
    }

}

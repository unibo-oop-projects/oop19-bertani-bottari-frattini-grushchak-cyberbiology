package model.genome.genes;

import java.util.Random;
import java.util.function.Function;

import model.entity.cell.standard.CellStandard;

/**
 * 
 * Mutation gene in some cases changes one gene in genome of cell.
 *
 */
public class MutationGene extends AbstractGeneDescription {
    private final Random rand = new Random();
    private final float mutatioinRate;

    /**
     * @param interpreter  transform the description key in correct description.
     * @param mutationRate a mutation rate during reproduction.
     */
    public MutationGene(final Function<String, String> interpreter, final int mutationRate) {
        super(() -> interpreter.apply("Mutation"));

        this.mutatioinRate = (float) mutationRate / 100;
    }

    @Override
    public final void launch(final CellStandard cell) {
        if (Math.random() < this.mutatioinRate) {
            final int position = rand.nextInt(cell.getNumberOfGenes());
            final int newGeneIndex = rand.nextInt(cell.getGenome().size());
            cell.mutateGene(position, newGeneIndex);
        }
    }

}

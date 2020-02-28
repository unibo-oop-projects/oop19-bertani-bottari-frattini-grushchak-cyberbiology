package model.genome.factory;

import model.genome.genes.MutationGene;
import model.genome.genes.PhotosynthesisGene;

/**
 * 
 * The Factory for create genes.
 *
 */
public interface GenesFactory {

    /**
     * @return a new {@link PhotosynthesisGene}.
     */
    PhotosynthesisGene createPhotosynthesisGene();

    /**
     * 
     * @return a new {@link MutationGene}.
     */
    MutationGene createMutationGene();

}

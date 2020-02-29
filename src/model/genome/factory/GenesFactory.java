package model.genome.factory;

import model.genome.genes.DeathGene;
import model.genome.genes.MineralsAbsorptionGene;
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
     * @return a new {@link MutationGene}.
     */
    MutationGene createMutationGene();

    /**
     * @return a new {@link DeathGene}.
     */
    DeathGene createDeathGene();
    
    /**
     * @return a new {@link MineralAbsorptionGene}.
     */
    MineralsAbsorptionGene createMineralsAbsorptionGene();

}

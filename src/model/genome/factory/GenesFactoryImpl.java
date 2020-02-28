package model.genome.factory;

import java.util.function.Function;

import model.genome.genes.MutationGene;
import model.genome.genes.PhotosynthesisGene;
import model.properties.genes.GenesData;

/**
 * 
 * A simple instance of GenesFactory.
 *
 */
public class GenesFactoryImpl implements GenesFactory {
    private final Function<String, String> interpreter;
    private final int worldHeight;
    private final int sunPenetration;
    private final int sunEnergy;
    private final int genesNumber;
    private final int mutationRate;

    /**
     * @param genesData {@link GenesData} is a instance with the genes data utilized
     *                  for creating genes.
     */
    public GenesFactoryImpl(final GenesData genesData) {
        this.interpreter = a -> a;

        this.worldHeight = genesData.getWorld().getWorldHeight();
        this.sunPenetration = genesData.getSunPenetration();
        this.sunEnergy = genesData.getSunEnergy();
        this.genesNumber = genesData.getNumberOfGenes();
        this.mutationRate = genesData.getMutationRate();
    }

    @Override
    public final PhotosynthesisGene createPhotosynthesisGene() {
        return new PhotosynthesisGene(interpreter, worldHeight, sunPenetration, sunEnergy);
    }

    @Override
    public final MutationGene createMutationGene() {
        return new MutationGene(interpreter, genesNumber, mutationRate);
    }

}

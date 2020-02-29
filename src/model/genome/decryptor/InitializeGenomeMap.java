package model.genome.decryptor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.genome.factory.GenesFactory;
import model.genome.factory.GenesFactoryImpl;
import model.genome.genes.Gene;
import model.properties.genes.GenesData;

/**
 * 
 * A class for a genome map creation and initialization .
 *
 */
public class InitializeGenomeMap {
    private final GenesData genesData;
    // The list with all possible indexes
    private final List<Integer> indexes;
    private final Random random = new Random();

    /**
     * @param genesData utilized by genes.
     * @param numberOfGenes the number of possible genes.
     */
    public InitializeGenomeMap(final GenesData genesData, final int numberOfGenes) {
        this.genesData = genesData;

        this.indexes = Stream.iterate(0, i -> i + 1)
                        .limit(numberOfGenes)
                        .collect(Collectors.toList());
    }

    /**
     * The method for create new genome map.
     * 
     * @return genome map.
     */
    public final Map<Integer, Gene> createMap() {
        final Map<Integer, Gene> map = new HashMap<>();
        final GenesFactory factory = new GenesFactoryImpl(genesData);

        map.put(getIndex(), factory.createPhotosynthesisGene());
        map.put(getIndex(), factory.createMutationGene());
        map.put(getIndex(), factory.createMineralsAbsorptionGene());

        return map;
    }

    /**
     * Extract casual index.
     * 
     * @return index for a gene.
     */
    private int getIndex() {
        if (indexes.isEmpty()) {
            throw new IllegalStateException("There are not free indexes for genes");
        }
        return indexes.remove(random.nextInt(indexes.size()));
    }

}

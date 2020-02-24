package model.genome.decryptor;

import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.genome.genes.Gene;
import model.genome.genes.MutationGene;
import model.genome.genes.PhotosynthesisGene;
import model.properties.GenesPropertiesPanel;

/**
 * 
 * A class for a genome map creation and initialization .
 *
 */
public class InitializeGenomeMap {
    private final GenesPropertiesPanel properties;
    // The list with all possible indexes
    private final List<Integer> indexes;
    private final Random random = new Random();

    /**
     * 
     * @param properties utilized by genes.
     */
    public InitializeGenomeMap(final GenesPropertiesPanel properties) {
        this.properties = properties;

        this.indexes = Stream.iterate(0, i -> i + 1)
                        .limit(this.properties.getNumberOfGenes())
                        .collect(Collectors.toList());
    }

    /**
     * The method for create new genome map.
     * 
     * @return genome map.
     */
    public final HashMap<Integer, Gene> createMap() {
        HashMap<Integer, Gene> map = new HashMap<>();

        map.put(getIndex(), new PhotosynthesisGene(this.properties));
        map.put(getIndex(), new MutationGene(properties));

        return map;
    }

    /**
     * Extract casual index.
     * 
     * @return index for a gene.
     */
    private int getIndex() {
        if (indexes.isEmpty()) {
            throw new IllegalStateException();
        }
        return indexes.remove(random.nextInt(indexes.size()));
    }

}

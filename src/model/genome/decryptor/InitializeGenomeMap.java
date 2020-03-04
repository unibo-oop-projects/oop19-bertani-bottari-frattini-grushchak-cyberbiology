package model.genome.decryptor;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.genome.factory.GenesEnum;
import model.genome.factory.GenesTable;
import model.genome.genes.Gene;

/**
 * 
 * A class for a genome map creation and initialization .
 *
 */
public class InitializeGenomeMap {
    private final GenesTable table;
    // The list with all possible indexes
    private final List<Integer> indexes;
    private final Random random = new Random();

    /**
     * @param numberOfGenes the number of possible genes.
     * @param table that can give access to genes.
     */
    public InitializeGenomeMap(final int numberOfGenes, final GenesTable table) {
        this.table = table;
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
        List<GenesEnum> enums = Arrays.asList(GenesEnum.values());
        enums.remove(GenesEnum.DEATH);
        List<Gene> list = table.getGenesList(enums);
        return list.stream().collect(Collectors.toMap(l -> getIndex(), g -> g));
    }

    /**
     * Extract casual index.
     * 
     * @return index for a gene.
     */
    private Integer getIndex() {
        if (indexes.isEmpty()) {
            throw new IllegalStateException("There are not free indexes for genes");
        }
        return indexes.remove(random.nextInt(indexes.size()));
    }

}

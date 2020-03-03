package model.genome.decryptor;

import java.util.Map;
import java.util.Optional;

import model.genome.factory.GenesTable;
import model.genome.genes.Gene;
import model.properties.genes.GenesData;

/**
 * 
 * A simple implementation of GeneDecryptor.
 *
 */
public class GeneDecryptorImpl implements GeneDecryptor {
    /**
     * A genome map from index to the corresponded Gene.
     */
    private final Map<Integer, Gene> genomeMap;

    /**
     * @param numberOfGenes the number of possible genes.
     * @param table that can give access to genes.
     */
    public GeneDecryptorImpl(final int numberOfGenes, final GenesTable table) {
        genomeMap = new InitializeGenomeMap(numberOfGenes, table).createMap();
    }

    @Override
    public final Gene getGene(final int index) {
        check(!isGenePresent(index));
        return this.genomeMap.get(index);
    }

    @Override
    public final boolean isGenePresent(final int index) {
        return this.genomeMap.containsKey(index);
    }

    // this method can be useful for creating a first cell
    @Override
    public final int getIndexOfGene(final Gene gene) {
        final Optional<Integer> index = genomeMap.entrySet().stream().filter(f -> f.getValue().equals(gene))
                .map(m -> m.getKey()).findFirst();
        check(index.isEmpty());
        return index.get();
    }

    private void check(final boolean exception) {
        if (exception) {
            throw new IllegalArgumentException("Invalid argument");
        }
    }
}

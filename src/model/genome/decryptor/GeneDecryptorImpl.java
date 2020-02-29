package model.genome.decryptor;

import java.util.Map;
import java.util.Optional;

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
     * @param genesData utilized by genes.
     * @param numberOfGenes the number of possible genes.
     */
    public GeneDecryptorImpl(final GenesData genesData, final int numberOfGenes) {
        genomeMap = new InitializeGenomeMap(genesData, numberOfGenes).createMap();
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

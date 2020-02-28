package model.genome.decryptor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.genome.genes.FirstGen;
import model.genome.genes.Gene;

/**
 * 
 * A simple implementation of GeneDecryptor.
 *
 */
public class GeneDecryptorImpl implements GeneDecryptor {
    /**
     * A genomeMap from index to the corresponded Gene.
     * Every initialization indexes are different.
     */
    private static Map<Integer, Gene> genomeMap = new HashMap<>() {
        private static final long serialVersionUID = 132234587117071376L;
        private final Random random = new Random();

        // The list with all possible indexes 
        private final List<Integer> indexes = Stream.iterate(0, i -> i + 1)
                                                    .limit(GENOME_SIZE)
                                                    .collect(Collectors.toList());

        {
            this.put(getIndex(), new FirstGen());
        }

        /**
         * Extract casual index
         * @return index for a gene
         */
        private int getIndex() {
            if (indexes.isEmpty()) { 
                throw new IllegalStateException();
            }
            return indexes.remove(random.nextInt(indexes.size()));
        }
    };

    private static final int GENOME_SIZE = 64;

    @Override
    public final Gene getGene(final int index) {
        check(!isGenePresent(index));
        return GeneDecryptorImpl.genomeMap.get(index);
    }

    @Override
    public final boolean isGenePresent(final int index) {
        return GeneDecryptorImpl.genomeMap.containsKey(index);
    }

    // this method can be useful for creating a first cell
    @Override
    public final int getIndexOfGene(final Gene gene) {
        Optional<Integer> index = genomeMap.entrySet().stream()
                                            .filter(f -> f.getValue().equals(gene))
                                            .map(m -> m.getKey())
                                            .findFirst();
        check(index.isEmpty());
        return index.get(); 
    }

    private void check(final boolean exception) {
        if (exception) {
            throw new IllegalArgumentException();
        }
    }

}

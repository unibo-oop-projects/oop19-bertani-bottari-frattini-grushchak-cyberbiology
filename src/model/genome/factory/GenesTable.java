package model.genome.factory;

import java.util.List;

import model.genome.genes.Gene;

/**
 * 
 * A interface for handle created genes, and offer access to them.
 *
 */
public interface GenesTable {

    /**
     * @param geneEnum one {@link GenesEnum} that represent a gene.
     * @return the gene that is associated with enum given in input.
     * @throws IllegalArgumentException if enum of input is not associated with a gene.
     */
    Gene getGene(GenesEnum geneEnum);

    /**
     * @param geneEnumList a list of {@link GenesEnum}.
     * @return the list with {@link Gene}s that are associated with GenesEnums.
     */
    List<Gene> getGenesList(List<GenesEnum> geneEnumList);
}

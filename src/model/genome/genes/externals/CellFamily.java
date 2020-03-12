package model.genome.genes.externals;

import model.entity.cell.standard.CellStandard;

/**
 * 
 * The interface for the genes classes that must determinate if the other cell
 * is a relative to the cell that has launched a gene.
 *
 */
public interface CellFamily {
    /**
     * If an another cell has more different genes in genome than TOLERANCE, so it
     * is not a relative to the cell that has launched a gene.
     */
    int TOLERANCE = 2;

    /**
     * Controls if two cells are relatives to each other.
     * @param cellA first cell.
     * @param cellB second cell.
     * @return true if cells are relatives to each other.
     */
    default boolean areRelative(final CellStandard cellA, final CellStandard cellB) {
        if (cellA.getCellTypeName() != cellB.getCellTypeName()
                || cellA.getGenome().size() != cellB.getGenome().size()) {
            return false;
        }
        final var genomeA = cellA.getGenome();
        final var genomeB = cellB.getGenome();
        int numberOfDifferentGenes = 0;
        for (int i = 0; i < genomeA.size(); i++) {
            if (genomeA.get(i) != genomeB.get(i)) {
                numberOfDifferentGenes++;
                if (numberOfDifferentGenes > TOLERANCE) {
                    return false;
                }
            }
        }
        return true;
    }

}

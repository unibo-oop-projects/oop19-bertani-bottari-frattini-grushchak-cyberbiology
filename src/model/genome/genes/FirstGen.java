package model.genome.genes;

import model.entity.cell.Cell;

/**
 * 
 * Something.
 *
 */
public class FirstGen implements Gene {

    @Override
    public void launch(final Cell cell) {
        System.out.println(getDescription());
    }

    @Override
    public final String getDescription() {
        return GeneDescriptor.extractDescription("lol");
    }

}

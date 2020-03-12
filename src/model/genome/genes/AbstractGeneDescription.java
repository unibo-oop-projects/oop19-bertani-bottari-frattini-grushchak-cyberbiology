package model.genome.genes;

import java.util.function.Supplier;

import model.entity.cell.standard.CellStandard;

/**
 * 
 * Abstract class that implement the method toString.
 *
 */
public abstract class AbstractGeneDescription implements Gene {
    private final Supplier<String> descriptor;

    /**
     * @param descriptor transform the description key in correct description.
     */
    protected AbstractGeneDescription(final Supplier<String> descriptor) {
        this.descriptor = descriptor;
    }

    @Override
    public abstract void launch(CellStandard cell);

    @Override
    public final String toString() {
        return descriptor.get();
    }

}

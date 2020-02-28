package model.genome.genes;

import java.util.function.Supplier;

import model.entity.cell.CellStandard;

abstract class AbstractDescriptionGene implements Gene {
    private final Supplier<String> descriptor;

    protected AbstractDescriptionGene(final Supplier<String> descriptor) {
        this.descriptor = descriptor;
    }

    public abstract void launch(CellStandard cell);

    @Override
    public String getDescription() {
        return descriptor.get();
    }

}

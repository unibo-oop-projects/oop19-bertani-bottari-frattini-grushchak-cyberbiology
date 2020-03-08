package model.genome.genes.externals;

import java.util.Optional;
import java.util.function.Supplier;

import model.direction.Direction;
import model.entity.Entity;
import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
import model.world.World;

/**
 * 
 * The abstract class that implements some common methods of genes that can communicate with the world.
 *
 */
public abstract class AbstractExternalGene extends AbstractGeneDescription {
    private final World world;

    /**
     * @param descriptor calls the interpreter to get the description of the key of a gene.
     * @param world  the current world of simulation.
     */
    protected AbstractExternalGene(final Supplier<String> descriptor, final World world) {
        super(descriptor);
        this.world = world;
    }

    @Override
    public abstract void launch(CellStandard cell);

    /**
     * @return the current world of simulation.
     */
    protected World getWorld() {
        return this.world;
    }

    /**
     * @param x the coordinate of the x-axis
     * @param y the coordinate of the y-axis
     * @param direction in which the cell looks for an entity.
     * @return optional of entity that is in direction of the cell.
     */
    protected Optional<Entity> getEntityInDirection(final int x, final int y, final Direction direction) {
        return getWorld().getCell(x + direction.movementAlongX(), y + direction.movementAlongY());
    }

    /**
     * If entity is an instance of {@link CellStandard} than cast it to CellStandard.
     * @param entity to cast.
     * @return CellStandard if the cast was successful, otherwise returns Optional.empty().
     */
    protected Optional<CellStandard> tryCastToCellStandard(final Optional<Entity> entity) {
        if (entity.isPresent() && entity.get() instanceof CellStandard) {
            return Optional.of((CellStandard) entity.get());
        }
        return Optional.empty();
    }
}

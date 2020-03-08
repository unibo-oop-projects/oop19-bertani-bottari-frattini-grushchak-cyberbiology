package model.genome.genes.externals;

import java.util.Optional;
import java.util.function.Function;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellStandard;
import model.genome.genes.AbstractGeneDescription;
import model.genome.genes.steps.GenomeStep;
import model.genome.genes.steps.GenomeStepEnum;
import model.world.World;

/**
 * 
 * This class makes cell look ahead, and in base what it sees effectuate a
 * genome jump.
 *
 */
public class LookAheadGene extends AbstractGeneDescription {
    private static final int TOLERANCE = 2;
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world       the current world of simulation.
     */
    public LookAheadGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Look ahead"));
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
        final Optional<Entity> something = world.getCell(cell.getX() + cell.getDirection().movementAlongX(),
                                                         cell.getY() + cell.getDirection().movementAlongY());
        if (something.isPresent()) {
            GenomeStep step;
            EntityTypeNameEnum type = something.get().getEntityType();
            if (type.equals(EntityTypeNameEnum.CELL)) {
                final Optional<CellStandard> cellToLook = tryCastToCellStandard(something);
                if (cellToLook.isEmpty()) {
                    step = GenomeStepEnum.ONE;
                } else {
                    if (areParents(cell, cellToLook.get())) {
                        step = GenomeStepEnum.TWO;
                    } else {
                        step = GenomeStepEnum.THREE;
                    }
                }
            } else if (type.equals(EntityTypeNameEnum.STONE)) {
                step = GenomeStepEnum.FOUR;
            } else {
                step = GenomeStepEnum.FIVE;
            }
            cell.getGeneValueWithOffsetAndJump(step.getStep());
        }
    }

    private boolean areParents(final CellStandard cell, final CellStandard cellToLook) {
        if (cell.getEntityType() != cellToLook.getEntityType() 
                || cell.getGenome().size() != cellToLook.getGenome().size()) {
            return false;
        }
        final var genomeA = cell.getGenome();
        final var genomeB = cellToLook.getGenome();
        int numberOfDifferentGenes = 0;
        for (int i = 0; i < genomeA.size(); i++) {
            if (genomeA.get(i) !=  genomeB.get(i)) {
                numberOfDifferentGenes++;
                if (numberOfDifferentGenes > TOLERANCE) {
                    return false;
                }
            }
        }
        return true;
    }

    private Optional<CellStandard> tryCastToCellStandard(final Optional<Entity> entity) {
        if (entity.isPresent() && entity.get() instanceof CellStandard) {
            return Optional.of((CellStandard) entity.get());
        }
        return Optional.empty();
    }

}

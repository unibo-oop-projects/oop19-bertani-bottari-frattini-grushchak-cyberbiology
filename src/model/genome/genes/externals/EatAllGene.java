package model.genome.genes.externals;

import java.util.Optional;
import java.util.function.Function;

import model.direction.Direction;
import model.direction.DirectionDecryptor;
import model.entity.Entity;
import model.entity.cell.CellStandard;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.fields.EnergyTypeEnum;
import model.genome.genes.AbstractGeneDescription;
import model.genome.genes.steps.GenomeStepEnum;
import model.world.World;

/**
 * 
 * A cell attack another cell in its direction.
 *
 */
public class EatAllGene extends AbstractGeneDescription {
    private static final float ENERGY_PORTION = 0.5F;
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world the current world of simulation.
     */
    public EatAllGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Eat all"));
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
        final int parameter = cell.getGeneValueWithOffsetAndJump(GenomeStepEnum.ONE.getStep());
        final Direction direction = DirectionDecryptor.getDirection(parameter);
        final Optional<Entity> something = world.getCell(cell.getX() + direction.movementAlongX(), 
                                                         cell.getY() + direction.movementAlongY());

        final Optional<CellStandard> cellToAttack = tryCastToCellStandard(something);
        if (cellToAttack.isPresent()) {
            final int energyToAdd = Math.round(ENERGY_PORTION * cellToAttack.get().getEnergy());
            cell.incrementEnergy(energyToAdd, EnergyTypeEnum.EATING);
            world.removeCell(cellToAttack.get().getX(), cellToAttack.get().getY());
        } 
        // TO DO eat dead cell.
    }

    private Optional<CellStandard> tryCastToCellStandard(final Optional<Entity> entity) {
        if (entity.isPresent() && entity.get() instanceof CellStandard) {
            return Optional.of((CellStandard) entity.get());
        }
        return Optional.empty();
    }

}

package model.genome.genes.externals;

import java.util.Optional;
import java.util.function.Function;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellStandard;
import model.world.World;

/**
 * 
 * If in direction of the cell is an another cell, the cell give mineral to the
 * another cell.
 * 
 */
public class GiveResourcesGene extends AbstractExternalGene {
    /**
     * @param interpreter transform the description key in correct description.
     * @param world       the current world of simulation.
     */
    public GiveResourcesGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Give resources"), world);
    }

    @Override
    public final void launch(final CellStandard cell) {
        final Optional<Entity> something = getEntityInDirection(cell.getX(), cell.getY(), cell.getDirection());

        if (something.isPresent() && something.get().getEntityType().equals(EntityTypeNameEnum.CELL)) {
            final Optional<CellStandard> receiverCell = tryCastToCellStandard(something);

            if (receiverCell.isPresent()) {
                final int minerals = cell.getMineral() / 4;
                cell.incrementMineral(-minerals);
                receiverCell.get().incrementMineral(minerals);

                final int energy = cell.getEnergy() / 4;
                cell.decrementEnergy(-energy);
                receiverCell.get().incrementEnergy(energy, energyType);
            }
        }

    }

}

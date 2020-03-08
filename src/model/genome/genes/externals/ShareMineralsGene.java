package model.genome.genes.externals;

import java.util.Optional;
import java.util.function.Function;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellStandard;
import model.world.World;

/**
 * 
 * If in direction of the cell is an another cell with less mineral, the cell
 * share mineral with another for make their energies equal.
 * 
 */
public class ShareMineralsGene extends AbstractExternalGene {
    /**
     * @param interpreter transform the description key in correct description.
     * @param world       the current world of simulation.
     */
    public ShareMineralsGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Share minerals"), world);
    }

    @Override
    public final void launch(final CellStandard cell) {
        final Optional<Entity> something = getEntityInDirection(cell.getX(), cell.getY(), cell.getDirection());

        if (something.isPresent() && something.get().getEntityType().equals(EntityTypeNameEnum.CELL)) {
            final Optional<CellStandard> receiverCell = tryCastToCellStandard(something);

            if (receiverCell.isPresent() && cell.getMineral() > receiverCell.get().getMineral()) {
                final int mineral = (cell.getMineral() - receiverCell.get().getMineral()) / 2;
                cell.incrementMineral(-mineral);
                receiverCell.get().incrementMineral(mineral);
            }
        }

    }

}

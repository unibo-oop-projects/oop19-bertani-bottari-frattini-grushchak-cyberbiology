package model.genome.genes.externals;

import java.util.Optional;
import java.util.function.Function;

import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellStandard;
import model.entity.cell.fields.EnergyTypeEnum;
import model.genome.genes.AbstractGeneDescription;
import model.world.World;

/**
 * 
 * If in direction of the cell is an another cell with less
 * energy, the cell share energy with another for make their energies equal.
 *
 */
public class ShareEnergyGene extends AbstractExternalGene {
    /**
     * @param interpreter transform the description key in correct description.
     * @param world       the current world of simulation.
     */
    public ShareEnergyGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Share energy"), world);
    }

    @Override
    public void launch(final CellStandard cell) {
        final Optional<Entity> something = getEntityInDirection(cell.getX(), cell.getY(), cell.getDirection());
        
        if(something.isPresent() && something.get().getEntityType().equals(EntityTypeNameEnum.CELL)) {
            final Optional<CellStandard> receiverCell  = tryCastToCellStandard(something);
            
            if(receiverCell.isPresent() && cell.getEnergy() > receiverCell.get().getEnergy()) {
                final int energy = (cell.getEnergy() - receiverCell.get().getEnergy()) / 2;
                cell.decrementEnergy(energy); 
                receiverCell.get().incrementEnergy(energy, EnergyTypeEnum.); // aggiungere tipo
            }
        }
    }
}

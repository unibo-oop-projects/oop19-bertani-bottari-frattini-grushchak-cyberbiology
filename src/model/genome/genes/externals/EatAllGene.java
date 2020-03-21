package model.genome.genes.externals;

import java.util.Optional;

import model.direction.Direction;
import model.direction.DirectionDecryptor;
import model.entity.Entity;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.cellDead.CellDead;
import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;
import model.genome.genes.steps.GenomeStepEnum;
import model.world.World;

/**
 * 
 * A cell attack another cell in its direction.
 *
 */
public class EatAllGene extends AbstractExternalGene implements CellFamily {
    private static final float ENERGY_PORTION = 0.5F;
    private final int nutritionOfDeadCell;
    /**
     * @param world the current world of simulation.
     */
    public EatAllGene(final World world, final int nutritionOfDeadCell) {
        super(world);
        this.nutritionOfDeadCell = nutritionOfDeadCell;
    }

    @Override
    public final void launch(final CellStandard cell) {
        final int parameter = cell.getGeneValueWithOffsetAndJump(GenomeStepEnum.ONE.getStep());
        final Direction direction = DirectionDecryptor.getDirection(parameter);
        final Optional<Entity> something = getEntityInDirection(cell.getX(), cell.getY(), direction);

        if(something.isPresent() && something.get().getEntityType().equals(EntityTypeNameEnum.CELL)) {
            final Optional<CellStandard> opCellToAttack = tryCastToCellStandard(something);
            if (opCellToAttack.isPresent() && !areRelative(cell, opCellToAttack.get())) {
                final CellStandard victim = opCellToAttack.get();
                
                if(cell.getMineral() < victim.getMineral()) {
                    cell.decrementMineral(victim.getMineral());
                    victim.decrementMineral(cell.getMineral());
                    if(cell.getEnergy()/2 < victim.getMineral()) {
                        victim.decrementMineral(cell.getEnergy()/2);
                        getWorld().removeCell(cell.getX(), cell.getY());
                        cell.deactive();
                    }else {
                        cell.decrementEnergy(victim.getMineral()*2);
                        final int energyToAdd = Math.round(ENERGY_PORTION * victim.getEnergy());
                        cell.incrementEnergy(energyToAdd + nutritionOfDeadCell, EnergyTypeEnum.EATING);
                        getWorld().removeCell(victim.getX(), victim.getY());
                        victim.deactive();
                    }
                }else {
                    cell.decrementMineral(victim.getMineral());
                    final int energyToAdd = Math.round(ENERGY_PORTION * victim.getEnergy());
                    cell.incrementEnergy(energyToAdd + nutritionOfDeadCell, EnergyTypeEnum.EATING);
                    getWorld().removeCell(victim.getX(), victim.getY());
                    victim.deactive();
                }
                
            }else {
               if(something.get() instanceof CellDead) {
                   cell.incrementEnergy(nutritionOfDeadCell, EnergyTypeEnum.EATING);
                   getWorld().removeCell(something.get().getX(), something.get().getY());
               }
            }
            //getWorld().tryMoveCell(cell.getX(), cell.getY(), direction);
        }
    }

    @Override
    public final String getDescription() {
        return "Eat all";
    }
}

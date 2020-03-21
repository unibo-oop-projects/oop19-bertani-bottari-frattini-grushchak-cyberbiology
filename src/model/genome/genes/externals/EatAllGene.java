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
            final Optional<CellStandard> cellToAttack = tryCastToCellStandard(something);
            if (cellToAttack.isPresent() && !areRelative(cell, cellToAttack.get())) {
                final int energyToAdd = Math.round(ENERGY_PORTION * cellToAttack.get().getEnergy());
                cell.incrementEnergy(energyToAdd, EnergyTypeEnum.EATING);
                //System.out.println("Cella che deve essere mangiata ha coordinate " +cellToAttack.get().getX() + " " + cellToAttack.get().getY());
                getWorld().removeCell(cellToAttack.get().getX(), cellToAttack.get().getY());
                cellToAttack.get().deactive();
            }else {
               if(something.get() instanceof CellDead) {
                   cell.incrementEnergy(nutritionOfDeadCell, EnergyTypeEnum.EATING);
                   getWorld().removeCell(something.get().getX(), something.get().getY());
               }
            }
            getWorld().tryMoveCell(cell.getX(), cell.getY(), direction);
        }
    }

    @Override
    public final String getDescription() {
        return "Eat all";
    }
}

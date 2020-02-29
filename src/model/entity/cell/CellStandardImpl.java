package model.entity.cell;

import model.direction.DirectionEnum;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.fields.Actions;
import model.entity.cell.fields.Age;
import model.entity.cell.fields.AgeImpl;
import model.entity.cell.fields.EnergyTypeEnum;
import model.entity.cell.fields.Genome;
import model.entity.cell.fields.GenomeImpl;

public class CellStandardImpl extends AbstractCell implements CellStandard {

    protected CellStandardImpl(final int x, final int y, final EntityTypeNameEnum entityTypeName, final CellTypeNameEnum cellTypeName) {
        super(x, y, entityTypeName, cellTypeName);
        // TODO Auto-generated constructor stub
    }

    /**
     * the direction of the cell.
     */
    private DirectionEnum direction;
    /**
     * the energy of the cell.
     */
    private int energy;
    /**
     * the mineral of the cell.
     */
    private int mineral;
    /**
     * the age of the cell.
     */
    private final Age age = new AgeImpl();
    /**
     * the GENOME.
     * 
     * a class with a method for genes manipulation and all genes data.
     */
    private final Genome genome = new GenomeImpl();
    /**
     * Actions are some action that the cell can do.
     */
    private final Actions actions = new ActionsImpl();

    private final CellTypeNameEnum cellTypeName = CellTypeNameEnum.CELL_STANDARD_ALIVE;

    @Override
    public final void setX(final int x) {
        this.x = x;
    }

    @Override
    public final void setY(final int y) {
        this.y = y;
    }

    @Override
    public final DirectionEnum getDirection() {
        return this.direction;
    }

    @Override
    public final void setDirection(final DirectionEnum direction) {
        this.direction = direction;
    }

    @Override
    public final int getEnergy() {
        return this.energy;
    }

    @Override
    public final void incrementMineral(final int value) {
        this.mineral += value;
        if (this.mineral >= MAX_MINERAL) {
            this.mineral = MAX_MINERAL - 1;
        } else if (this.mineral < 0) {
            this.mineral = 0;
        }
    }

    @Override
    public final void incrementEnergy(final int value, final EnergyTypeEnum energyType) {
        this.energy += value;
        if (this.energy >= MAX_ENERGY) {
            this.energy = MAX_ENERGY - 1;
        } else if (this.energy < 0) {
            this.energy = 0;
        }
    }

    @Override
    public final void run() {
        this.age.increment();
        if (this.age.isDead()) {
            suicide();
        }
        if (energyDrain()) {
            this.genome.startGene();
        }

    }

    private void suicide() {
        this.actions.becomeDead();
    }

    private boolean energyDrain() {
        this.energy -= ENERGY_FOR_RUN;
        if (this.energy < 0) {
            suicide();
            return false;
        }
        return true;
    }

}

package model.entity.cell.standard;

import java.util.List;

import model.direction.Direction;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.AbstractCell;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.standard.action.ActionsManipulation;
import model.entity.cell.standard.age.AgeImpl;
import model.entity.cell.standard.age.AgeManipulation;
import model.entity.cell.standard.genome.GenomeManipulation;
import model.entity.cell.standard.history.HistoryImpl;
import model.entity.cell.standard.history.HistoryManipulation;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;
import model.properties.cells.CellData;

public class CellStandardImpl extends AbstractCell implements CellStandard {

    public CellStandardImpl(final int x, final int y, final EntityTypeNameEnum entityTypeName,
            final CellTypeNameEnum cellTypeName, final Direction direction, final int energy, final int mineral,
            final CellData cellData, final ActionsManipulation action, final GenomeManipulation genome) {
        super(x, y);
        this.direction = direction;
        this.energy = energy;
        this.mineral = mineral;
        this.cellData = cellData;
        this.actions = action;
        this.age = new AgeImpl(this.cellData.getMaxAge());
        this.genome = genome;
        this.active = true;
    }

    private boolean active = true;
    private final CellData cellData;
    /**
     * the direction of the cell.
     */
    private Direction direction;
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
    private final AgeManipulation age;
    /**
     * the GENOME.
     * 
     * a class with a method for genes manipulation and all genes data.
     */
    private final GenomeManipulation genome;
    /**
     * Actions are some action that the cell can do.
     */
    private final ActionsManipulation actions;
    /**
     * the hystory memory obj to store all the info.
     * 
     */
    private final HistoryManipulation history = new HistoryImpl();

    @Override
    public final void setX(final int x) {
        this.check();
        this.x = x;
    }

    @Override
    public final void setY(final int y) {
        this.check();
        this.y = y;
    }

    @Override
    public final Direction getDirection() {
        return this.direction;
    }

    @Override
    public final void setDirection(final Direction direction) {
        this.check();
        this.direction = direction;
    }

    @Override
    public final int getEnergy() {
        return this.energy;
    }

    @Override
    public final void incrementMineral(final int value) {
        this.check();
        if (value < 0) {
            throw new IllegalArgumentException();
        }
        this.mineral += value;
        if (this.mineral >= this.cellData.getMaxMinerals()) {
            this.mineral = this.cellData.getMaxMinerals();
        }
    }

    @Override
    public final void incrementEnergy(final int value, final EnergyTypeEnum energyType) {
        this.check();
        if (value < 0) {
            throw new IllegalArgumentException();
        }
        this.energy += value;
        this.history.addEnergy(value, energyType);
        if (this.energy >= this.cellData.getMaxEnergy()) {
            this.energy = this.cellData.getMaxEnergy();
        }
    }

    @Override
    public final void run() {
        this.check();
        // age
        System.out.println("my name is" + this.toString());
        this.age.increment();
        if (this.age.isDead()) {
            System.out.println("i am dead at age: " + this.getAge());
            suicide();
        } else {
            // energy and gene
            if (energyDrain()) {
                this.genome.startGene(this);
            }
            // reproduce
            if (this.energy == this.cellData.getMaxEnergy()) {
                this.actions.reproduce(this);
            }
        }
    }

    private void suicide() {
        this.actions.becomeDead(this);
    }

    private boolean energyDrain() {
        this.energy -= this.cellData.getTurnCost();
        if (this.energy < 0) {
            suicide();
            return false;
        }
        return true;
    }

    @Override
    public final int getMineral() {
        return this.mineral;
    }

    @Override
    public final void mutateGene(final int index, final int gene) {
        this.check();
        this.genome.mutateGene(index, gene);
    }

    @Override
    public final int getGeneValue(final int index) {
        return this.genome.getGeneValue(index);
    }

    @Override
    public final int getGeneIndex(final int value) {
        return this.genome.getGeneIndex(value);
    }

    @Override
    public final int getGeneValueWithOffsetAndJump(final int offset) {
        return this.genome.getGeneValueWithOffsetAndJump(offset);
    }

    @Override
    public final void setGene(final int index, final int value) {
        this.check();
        this.genome.setGene(index, value);
    }

    @Override
    public final int getAge() {
        return this.age.getAge();
    }

    @Override
    public final int getNumberOfGenes() {
        return this.genome.getNumberOfGenes();
    }

    @Override
    public final CellStandard makeChild() {
        this.check();
        this.energy = this.energy / 2;
        this.mineral = this.mineral / 2;
        var newCell = this.actions.dupicate(this, this.cellData);
        newCell.resetAge();

        return newCell;
    }

    public final List<Integer> getGenome() {
        return this.genome.getGenome();
    }

    private void check() {
        if (!this.active) {
            throw new IllegalCellDeactiveException("you can't call me, I'm dead, leave me alone!");
        }
    }

    @Override
    public final void decrementEnergy(final int value) {
        this.check();
        if (value < 0) {
            throw new IllegalArgumentException();
        }
        this.energy -= value;
        if (this.energy < 0) {
            this.energy = 0;
        }
    }

    @Override
    public final void decrementMineral(final int value) {
        this.check();
        if (value < 0) {
            throw new IllegalArgumentException();
        }
        this.energy -= value;
        if (this.energy < 0) {
            this.energy = 0;
        }
    }

    @Override
    public final void resetAge() {
        this.age.resetAge();
    }

    @Override
    public final CellTypeNameEnum getCellTypeName() {
        return CellTypeNameEnum.CELL_STANDARD_ALIVE;
    }

    @Override
    public final ActionsManipulation getAction() {
        return this.actions.getAction();
    }

    @Override
    public final boolean getState() {
        return this.active;
    }

    @Override
    public final void deactive() {
        this.active = false;
    }

    @Override
    public final int getTotalEnergyGained() {
        return this.history.getTotalEnergyGained();
    }

    @Override
    public final int getSpecificEnergyGained(final EnergyTypeEnum energyType) {
        return this.history.getSpecificEnergyGained(energyType);
    }
}

package model.entity.cell.standard;

import java.util.ArrayList;
import java.util.List;

import model.direction.Direction;
import model.direction.DirectionEnum;
import model.entity.EntityTypeNameEnum;
import model.entity.cell.CellTypeNameEnum;
import model.entity.cell.standard.action.ActionsManipulation;
import model.entity.cell.standard.age.AgeImpl;
import model.entity.cell.standard.age.AgeManipulation;
import model.entity.cell.standard.genome.GenomeImpl;
import model.entity.cell.standard.genome.GenomeManipulation;
import model.properties.cells.CellData;

public class CellStandardBuilderImpl implements CellStandardBuilder {

    private int x = 0;
    private int y = 0;
    private Direction direction = DirectionEnum.NORTH;
    /**
     * the energy of the cell.
     */
    private int energy = 0;
    /**
     * the mineral of the cell.
     */
    private int mineral = 0;
    /**
     * the age of the cell.
     */
    private AgeManipulation age;
    /**
     * the GENOME.
     * 
     * a class with a method for genes manipulation and all genes data.
     */
    private GenomeManipulation genome;
    /**
     * Actions are some action that the cell can do.
     */
    private ActionsManipulation actions;

    private CellTypeNameEnum cellTypeName = CellTypeNameEnum.CELL_STANDARD_ALIVE;

    private final CellData cellData;

    public CellStandardBuilderImpl(final CellData cellData) {
        this.cellData = cellData;
    }

    /**
     * @param direction the direction to set
     * @return the builder
     */
    public CellStandardBuilder setDirection(final Direction direction) {
        this.direction = direction;
        return this;
    }

    /**
     * @param energy the energy to set
     * @return the builder
     */
    public CellStandardBuilder setEnergy(final int energy) {
        this.energy = energy;
        return this;
    }

    /**
     * @param mineral the mineral to set
     * @return the builder
     */
    public CellStandardBuilder setMineral(final int mineral) {
        this.mineral = mineral;
        return this;
    }

    /**
     * @param genome the genome to set
     * @return the builder
     */
    public CellStandardBuilder setGenome(final List<Integer> genome) {
        List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < genome.size(); i++) {
            list.add(genome.get(i));
        }
        this.genome = new GenomeImpl(this.cellData.getGeneDecryptor(), this.cellData.getNumberOfGenes(), list);

        return this;
    }

    /**
     * @param actions the actions to set
     * @return the builder
     */
    public CellStandardBuilder setActions(final ActionsManipulation actions) {
        this.actions = actions;
        return this;
    }

    @Override
    public CellStandardBuilder setX(int x) {
        this.x=x;
        return this;
    }

    @Override
    public CellStandardBuilder setY(int y) {
        this.y=y;
        return this;
    }

    @Override
    public final CellStandard build() {
        if (this.actions == null || this.genome == null) {
            System.out.println("action = "+this.actions.toString());
            System.out.println("genome = "+this.genome.toString());
            throw new IllegalStateException();
        }

        if (this.age == null) {
            this.age = new AgeImpl(this.cellData.getMaxAge());
        }

        return new CellStandardImpl(x, y, EntityTypeNameEnum.CELL, cellTypeName, direction, energy, mineral, cellData,
                actions, genome);
    }


}

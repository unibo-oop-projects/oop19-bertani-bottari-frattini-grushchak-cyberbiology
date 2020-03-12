package model.entity.cell.standard;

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

    private CellData cellData = null;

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
        System.out.println("aaaaaaaaaaaaaaa" + genome.size());
        System.out.println("gene Decryptor" + this.cellData);
        
        this.genome = new GenomeImpl(genome.size(), this.cellData.getGeneDecryptor(),
                this.cellData.getNumberOfGenes());
        for (int i = 0; i < genome.size(); i++) {
            this.genome.setGene(i, genome.get(i));
        }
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

    /**
     * @param the cell data 
     * @return the builder
     */ 
    @Override
    public CellStandardBuilder setCellData(CellData cellData) {
        this.cellData= cellData;
        return this;
    }


    @Override
    public final CellStandard build() {
        if (this.cellData == null || this.actions == null) {
            throw new IllegalStateException();
        }
        
        if (this.genome == null) {
            this.genome = new GenomeImpl(this.cellData.getGenomeSize(), this.cellData.getGeneDecryptor(),
                    this.cellData.getNumberOfGenes());
        }
        if (this.age == null) {
            this.age = new AgeImpl(this.cellData.getMaxAge());
        }
        

        return new CellStandardImpl(x, y, EntityTypeNameEnum.CELL, cellTypeName, direction,
                energy, mineral, cellData, actions, genome);
    }




}

package model.entity.cell.fields;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import model.genome.decryptor.GeneDecryptor;
import model.genome.genes.Gene;

public class GenomeImpl implements Genome {
    /**
     * the genome list. i choose a linked list because i assume that there is a lot
     * of mutation.
     */
    private final List<Integer> genome = new LinkedList();
    /**
     * pointer of current gene.
     */
    private int current = 0;
    /**
     * the side of genome.
     */
    private int size;
    /**
     * random for some function.
     */
    private final Random rand = new Random();

    private final GeneDecryptor geneDecryptor;

    public GenomeImpl(final int genomeSize, final GeneDecryptor geneDecryptor) {
        this.size = genomeSize;
        this.geneDecryptor = geneDecryptor;

        for (int i = 0; i < size; i++) {
            genome.add(this.geneDecryptor.getIndexOfGene(new Gene()));
        }
    }

    @Override 
    public final int generateRandomGene() { 
        return rand.nextInt(this.geneDecryptor.); 
    }
 
    @Override
    public final void changeSideLength(final int value) {
        this.size += value;
        if (!(this.size > 0)) {
            throw new IndexOutOfBoundsException();
        }
        if (value > 0) {
            for (int i = 0; i < value; i++) {
                genome.add(generateRandomGene());
            }
        }
    }

    @Override
    public final void startGene() {
        // TODO Auto-generated method stub
        this.geneDecryptor.getGene(this.current);
        this.current = round(1);
    }

    @Override
    public final int getGeneValue(final int index) {
        return this.genome.get(round(index));
    }

    @Override
    public final int getGeneIndex(final int value) {
        return this.genome.indexOf(value);
    }

    @Override
    public final void setGene(final int index, final int value) {
        this.genome.set(round(index), value);
    }

    @Override
    public final int getGeneValueWithOffsetAndJump(final int offset) {
        this.current = round(offset);
        return this.genome.get(this.current);
    }

    @Override
    public final int getSize() {
        return this.size;
    }

    private int round(final int value) {
        return ((this.current + value) % this.size);
    }

}

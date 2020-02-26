package model.genome.genes;

import model.entity.cell.Cell;

public class PhotosynthesisGene implements Gene{
    

    @Override
    public void launch(Cell cell) {
        //ce
    }

    @Override
    public String getDescription() {
        return GeneDescriptor.extractDescription("Photosynthesis");
    }

}

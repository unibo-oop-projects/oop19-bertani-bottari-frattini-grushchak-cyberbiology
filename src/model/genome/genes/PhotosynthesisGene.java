package model.genome.genes;

import model.cell.Cell;

public class PhotosynthesisGene implements Gene{

    @Override
    public void launch(Cell cell) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public String getDescription() {
        return GeneDescriptor.extractDescription("Photosynthesis");
    }

}

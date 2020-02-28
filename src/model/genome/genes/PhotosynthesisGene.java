package model.genome.genes;

import model.entity.cell.CellStandard;
import model.properties.genes.GenesData;


/**
 * Implementation of Photosynthesis gene.
 */
public class PhotosynthesisGene implements Gene {
    private final GenesData properties;

    /**
     * @param properties The global properties of genes.
     */
    public PhotosynthesisGene(final GenesData properties) {
        this.properties = properties;
    }

    @Override
    public final void launch(final CellStandard cell) {
        float position = (1 - /*cell.getY*/ 4/this.properties.getWorld().getWorldHeight());
        if( position >= properties.getSunPenetration()){
            int energy = Math.round(position*properties.getSunEnergy());
            //cell.incrementEnergy(energy);
        }
    }

    @Override
    public final String getDescription() {
        return null;//properties.getResourseBundle().getString("Photosynthesis");
    }

}

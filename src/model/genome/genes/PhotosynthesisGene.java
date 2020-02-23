package model.genome.genes;

import model.cell.Cell;
import model.properties.GenesPropertiesPanel;

/**
 * 
 * Implementation of Photosynthesis gene.
 *
 */
public class PhotosynthesisGene implements Gene {
    private final GenesPropertiesPanel properties;

    /**
     * 
     * @param properties The global properties of genes.
     */
    public PhotosynthesisGene(final GenesPropertiesPanel properties) {
        this.properties = properties;
    }

    @Override
    public final void launch(final Cell cell) {
        float position = /*cell.getY*/4/this.properties.getWorldHeight();
        if( position >= properties.getSunDepth()){
            int energy = Math.round(position*properties.getSunEfficiency());
            //cell.incrementEnergy(energy);
        }
    }

    @Override
    public final String getDescription() {
        return properties.getResourseBundle().getString("Photosynthesis");
    }

}

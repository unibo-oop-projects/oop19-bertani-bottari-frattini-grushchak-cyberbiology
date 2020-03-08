package model.genome.genes;

import java.util.function.Function;

import model.entity.cell.CellStandard;
import model.entity.cell.fields.EnergyTypeEnum;

/**
 * The photosynthesis gene give to a cell energy if it is in the sun penetration zone.
 */
public class PhotosynthesisGene extends AbstractGeneDescription {
    private final int worldHeight;
    private final int sunEnergy;
    private final float sunPenetration;

    /**
     * @param interpreter transform the description key in correct description.
     * @param worldHeight the world height.
     * @param sunPenetration at what depth cells can perform photosynthesis.
     * @param sunEnergy how effective is photosynthesis.
     */
    public PhotosynthesisGene(final Function<String, String> interpreter,
                                                    final int worldHeight,
                                                    final int sunPenetration,
                                                    final int sunEnergy) {
        super(() -> interpreter.apply("Photosynthesis"));
        this.worldHeight = worldHeight;
        this.sunPenetration = (float) sunPenetration / 100; // cast
        this.sunEnergy = sunEnergy;
    }

    @Override
    public final void launch(final CellStandard cell) {
        final float depth = cell.getY() / this.worldHeight;
        if (depth  <= this.sunPenetration) {
            final float relativeDepth = cell.getY() / this.sunPenetration;
            final int energy = Math.round((1 -  relativeDepth) * this.sunEnergy);
            cell.incrementEnergy(energy, EnergyTypeEnum.PHOTOSYNTHESIS);
        }
    }

}

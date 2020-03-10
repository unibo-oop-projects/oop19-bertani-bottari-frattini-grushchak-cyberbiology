package model.genome.genes;

import java.util.function.Function;

import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;
import model.world.World;

/**
 * 
 * This instance transform minerals of cell to energy. 
 *
 */
public class DigestMineralsGene extends AbstractGeneDescription {
    private final int mineralsToDigest = 100;

    /**
     * @param interpreter  transform the description key in correct description.
     */
    public DigestMineralsGene(final Function<String, String> interpreter) {
        super(() -> interpreter.apply("Digest minerals"));
    }

    @Override
    public final  void launch(final CellStandard cell) {
        if(cell.getMinerals() > this.mineralsToDigest) {
            cell.incrementMineral(-mineralsToDigest);
            cell.incrementEnergy(mineralsToDigest, EnergyTypeEnum.CONVERTING_MINERAL);
        }
    }

}

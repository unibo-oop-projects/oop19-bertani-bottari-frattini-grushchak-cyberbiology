package model.genome.genes;

import java.util.function.Function;

<<<<<<< HEAD
import model.entity.cell.CellStandard;
import model.entity.cell.fields.EnergyTypeEnum;
=======
import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;
import model.world.World;
>>>>>>> Cells

/**
 * 
 * This instance transform minerals of cell to energy. 
 *
 */
public class DigestMineralsGene extends AbstractGeneDescription {
    private static final int MINERALS_TO_DIGEST = 100;

    /**
     * @param interpreter  transform the description key in correct description.
     */
    public DigestMineralsGene(final Function<String, String> interpreter) {
        super(() -> interpreter.apply("Digest minerals"));
    }

    @Override
    public final  void launch(final CellStandard cell) {
        if (cell.getMineral() > MINERALS_TO_DIGEST) {
            cell.incrementMineral(-MINERALS_TO_DIGEST);
            cell.incrementEnergy(MINERALS_TO_DIGEST, EnergyTypeEnum.CONVERTING_MINERAL);
        }
    }

}

package model.genome.genes;

import java.util.function.Function;

import model.direction.DirectionEnum;
<<<<<<< HEAD
import model.entity.cell.CellStandard;
import model.genome.genes.steps.GenomeStepEnum;
=======
import model.entity.cell.standard.CellStandard;
>>>>>>> Cells

/**
 * 
 * Change direction of cell in a horizontal direction.
 *
 */
public class HorizontallyAligningGene extends AbstractGeneDescription {

    /**
     * @param interpreter transform the description key in correct description.
     */
    public HorizontallyAligningGene(final Function<String, String> interpreter) {
        super(() -> interpreter.apply("Horizontally aligning"));
    }

    @Override
    public final void launch(final CellStandard cell) {
        final int parameter = cell.getGeneValueWithOffsetAndJump(GenomeStepEnum.ONE.getStep());
        if (cell.getNumberOfGenes() / 2 > parameter) {
            cell.setDirection(DirectionEnum.EAST);
        } else {
            cell.setDirection(DirectionEnum.WEST);
        }

    }

}

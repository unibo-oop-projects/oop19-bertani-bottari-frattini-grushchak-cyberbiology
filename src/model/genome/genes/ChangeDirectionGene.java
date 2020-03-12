package model.genome.genes;

import java.util.function.Function;

import model.direction.Direction;
import model.direction.DirectionDecryptor;
<<<<<<< HEAD
import model.entity.cell.CellStandard;
=======
import model.direction.DirectionDecryptorImpl;
import model.entity.cell.standard.CellStandard;
>>>>>>> Cells
import model.genome.genes.steps.GenomeStepEnum;

/**
 * 
 * Change the direction of a cell.
 *
 */
public class ChangeDirectionGene extends AbstractGeneDescription {

    /**
     * @param interpreter transform the description key in correct description.
     */
    public ChangeDirectionGene(final Function<String, String> interpreter) {
        super(() -> interpreter.apply("Change direction"));
    }

    @Override
    public final void launch(final CellStandard cell) {
         final int parameter = cell.getGeneValueWithOffsetAndJump(GenomeStepEnum.ONE.getStep());
         final Direction direction = DirectionDecryptor.getDirection(parameter);
         cell.setDirection(direction);
    }

}

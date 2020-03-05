package model.genome.genes;

import java.util.function.Function;

import model.direction.Direction;
import model.direction.DirectionDecryptor;
import model.direction.DirectionDecryptorImpl;
import model.entity.cell.CellStandard;
import model.genome.genes.steps.GenomeStepEnum;

/**
 * 
 * Change the direction of a cell.
 *
 */
public class ChangeDirectionGene extends AbstractGeneDescription {
    private final DirectionDecryptor directionDecryptor;

    /**
     * @param interpreter transform the description key in correct description.
     */
    public ChangeDirectionGene(final Function<String, String> interpreter) {
        super(() -> interpreter.apply("Change direction"));
        this.directionDecryptor = new DirectionDecryptorImpl();
    }

    @Override
    public final void launch(final CellStandard cell) {
         final int parameter = cell.getGeneValueWithOffsetAndJump(GenomeStepEnum.ONE.getStep());
         final Direction direction = this.directionDecryptor.getDirection(parameter);
         cell.setDirection(direction);
    }

}

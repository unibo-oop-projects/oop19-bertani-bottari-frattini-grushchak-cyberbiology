package model.genome.genes;

import java.util.function.Function;

import model.direction.DirectionEnum;
import model.entity.cell.standard.CellStandard;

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
        if (Math.random() > 0.5F) {
            cell.setDirection(DirectionEnum.EAST);
        } else {
            cell.setDirection(DirectionEnum.WEST);
        }

    }

}

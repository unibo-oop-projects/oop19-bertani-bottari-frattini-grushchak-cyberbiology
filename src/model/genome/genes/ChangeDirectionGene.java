package model.genome.genes;

import java.util.function.Function;

import model.direction.Direction;
import model.direction.DirectionDecryptor;
import model.direction.DirectionDecryptorImpl;
import model.entity.cell.CellStandard;
import model.world.World;

/**
 * 
 * Change the direction of a cell.
 *
 */
public class ChangeDirectionGene extends AbstractGeneDescription implements Gene {
    private final DirectionDecryptor directionDecryptor;
    private final World world;

    /**
     * @param interpreter transform the description key in correct description.
     * @param world the current world of simulation.
     */
    public ChangeDirectionGene(final Function<String, String> interpreter, final World world) {
        super(() -> interpreter.apply("Change direction"));
        this.directionDecryptor = new DirectionDecryptorImpl();
        this.world = world;
    }

    @Override
    public final void launch(final CellStandard cell) {
         final int parameter = cell.getGenome.round(GenomeStepImpl.ONE);
         Direction direction = this.directionDecryptor.getDirection(parameter);
         cell.setDirection(direction);
    }

}

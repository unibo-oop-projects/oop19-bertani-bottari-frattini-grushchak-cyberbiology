package model.direction;

/**
 * 
 * A class that transform a parameter into a direction.
 *
 */
public class DirectionDecryptorImpl implements DirectionDecryptor {
    @Override
    public final Direction getDirection(final int parameter) {
        if (parameter < 0) {
            throw new IllegalArgumentException("The parameter can't be negative");
        }
        return DirectionEnum.getDirection(parameter % DirectionEnum.SIZE);
    }

}

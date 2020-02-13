package model.direction;

/**
 * 
 * A class that transform a parameter into a direction.
 *
 */
public class DirectionDecryptorImpl implements DirectionDecryptor {
    @Override
    public final DirectionEnum getDirection(final int parameter) {
        if (parameter < 0) {
            throw new IllegalArgumentException();
        }
        return DirectionEnumImpl.getDirection(parameter % DirectionEnumImpl.SIZE);
    }

}

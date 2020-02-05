package model.direction;

/**
 * 
 * A class that transform a parameter into a direction.
 *
 */
public class DirectionDecryptorImpl implements DirectionDecryptor {
    /**
     * 
     */
    @Override
    public DirectionEnum getDirection(final int parameter) {
        return DirectionEnumImpl.getDirection(parameter % DirectionEnumImpl.SIZE);
    }

}

package model.direction;

/**
 * 
 * A simple interface for decrypting integers into directions.
 *
 */
public interface DirectionDecryptor {
    /**
     * 
     * @param parameter which must be transformed in direction.
     * @return a direction that corresponds to the parameter.
     * @throws IllegalArgumentException if the parameter is less than zero. 
     */
    static Direction getDirection(final int parameter) {
        if (parameter < 0) {
            throw new IllegalArgumentException("The parameter can't be negative");
        }
        return DirectionEnum.getDirection(parameter % DirectionEnum.SIZE);
    }
}

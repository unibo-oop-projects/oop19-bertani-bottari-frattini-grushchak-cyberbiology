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
     */
    static Direction getDirection(final int parameter) {
        if (parameter < 0) {
            return DirectionEnum.getDirection(Math.abs((parameter + DirectionEnum.SIZE)));
        }
        return DirectionEnum.getDirection(parameter % DirectionEnum.SIZE);
    }
}

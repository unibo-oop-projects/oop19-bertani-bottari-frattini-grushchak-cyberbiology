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
    DirectionEnum getDirection(int parameter);
}

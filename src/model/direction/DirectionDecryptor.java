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
    DirectionEnum getDirection(int parameter);
}

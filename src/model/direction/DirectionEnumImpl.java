package model.direction;

import java.util.HashMap;
import java.util.Map;

/**
 * 
 * Implementation of interface for all possible directions. Each compass points
 * match a pair of integer.
 *
 */
public enum DirectionEnumImpl implements DirectionEnum {
    /**
     * Names of relative coordinations compare with a pair.
     * 
     */
    EAST(0, 1, 0), NORTHEAST(1, 1, -1), NORTH(2, 0, -1), NORTHWEST(3, -1, -1), WEST(4, -1, 0), SOUTHWEST(5, -1, 1), SOUTH(6, 0, 1), SOUTHEAST(7, 1, 1);

    /**
     * The number of directions.
     */
    public static final int SIZE = DirectionEnumImpl.values().length;

    /**
     * The map from index to direction.
     */
    private static final Map<Integer, DirectionEnumImpl>  DIRECTION_MAP = new HashMap<>() {
        private static final long serialVersionUID = -7069331028250445469L;

        {
            int i = 0;
            for (DirectionEnumImpl direction : DirectionEnumImpl.values()) {
                this.put(i++, direction);
            }
        }
    };

    private final int x;
    private final int y;

    DirectionEnumImpl(final int  index, final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * If index is not present in map lunch illegalArgumentExceptin.
     * @param index of direction.
     * @return the direction of this index.
     */
    public static DirectionEnum getDirection(final int index) {
        if (!DIRECTION_MAP.containsKey(index)) {
            throw new IllegalArgumentException();
        }
        return DIRECTION_MAP.get(index);
    }

    @Override
    public int movementAlongX() {
        return this.x;
    }

    @Override
    public int movementAlongY() {
        return this.y;
    }

}

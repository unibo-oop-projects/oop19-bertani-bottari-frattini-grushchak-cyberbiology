package model.direction;

/**
 * 
 * Implementation of interface for all possible directions. Each compass points
 * match a pair of integer.
 *
 */
public enum DirectionEnumImpl implements DirectionEnum {
    /**
     * Name of relative coordinations compare with a pair.
     * 
     */
    EAST(1, 0), NORTHEAST(1, -1), NORTH(0, -1), NORTHWEST(-1, -1), WEST(-1, 0), SOUTHWEST(-1, 1), SOUTH(0, 1), SOUTHEAST(1, 1);

    private final int x;
    private final int y;

    DirectionEnumImpl(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public int getY() {
        return this.y;
    }

}

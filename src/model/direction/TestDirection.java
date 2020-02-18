package model.direction;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * 
 * Simple tests for directions methods.
 *
 */
public class TestDirection {

    /**
     * DirectionDecriptor test.
     */
    @Test
    public void testDirectionDecriptorImpl() {
        final DirectionDecryptor decr = new DirectionDecryptorImpl();
        int i = 0;
        assertEquals(decr.getDirection(i), DirectionEnumImpl.EAST);
        i = i + DirectionEnumImpl.SIZE;
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.EAST);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.NORTHEAST);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.NORTH);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.NORTHWEST);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.WEST);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.SOUTHWEST);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.SOUTH);
        assertEquals(decr.getDirection(i++), DirectionEnumImpl.SOUTHEAST);
        assertEquals(decr.getDirection(i), DirectionEnumImpl.EAST);
        // caso
        assertEquals(decr.getDirection(i), DirectionEnumImpl.EAST);
        assertEquals(decr.getDirection(i), DirectionEnumImpl.EAST);
        assertEquals(decr.getDirection(i + 10), DirectionEnumImpl.EAST);
        assertEquals(decr.getDirection(i + 20), DirectionEnumImpl.EAST);

    }

    /**
     * Test correct exception lunch.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testException() {
        new DirectionDecryptorImpl().getDirection(-1);
        DirectionEnumImpl.getDirection(-1);
        DirectionEnumImpl.getDirection(DirectionEnumImpl.SIZE + 1);
    }
}

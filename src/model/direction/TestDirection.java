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
        assertEquals(decr.getDirection(i), DirectionEnum.EAST);
        i = i + DirectionEnum.SIZE;
        assertEquals(decr.getDirection(i++), DirectionEnum.EAST);
        assertEquals(decr.getDirection(i++), DirectionEnum.NORTHEAST);
        assertEquals(decr.getDirection(i++), DirectionEnum.NORTH);
        assertEquals(decr.getDirection(i++), DirectionEnum.NORTHWEST);
        assertEquals(decr.getDirection(i++), DirectionEnum.WEST);
        assertEquals(decr.getDirection(i++), DirectionEnum.SOUTHWEST);
        assertEquals(decr.getDirection(i++), DirectionEnum.SOUTH);
        assertEquals(decr.getDirection(i++), DirectionEnum.SOUTHEAST);
        assertEquals(decr.getDirection(i), DirectionEnum.EAST);

    }

    /**
     * Test correct exception lunch.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testException() {
        new DirectionDecryptorImpl().getDirection(-1);
        DirectionEnum.getDirection(-1);
        DirectionEnum.getDirection(DirectionEnum.SIZE + 1);
    }
}

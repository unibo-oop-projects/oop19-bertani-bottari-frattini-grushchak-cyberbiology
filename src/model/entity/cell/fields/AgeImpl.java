/**
 * 
 */
package model.entity.cell.fields;

/**
 * 
 *
 */
public class AgeImpl implements Age {
    /**
     * the age of the cell.
     */
    private int age = 0;
    /**
     * the max age of the cell.
     */
    private final int MAX_AGE = 100;

    @Override
    public final int getAge() {
        return this.age;
    }

    @Override
    public final void increment() {
        this.age++;
    }

    @Override
    public final boolean isDead() {
        return this.age > MAX_AGE;
    }

}

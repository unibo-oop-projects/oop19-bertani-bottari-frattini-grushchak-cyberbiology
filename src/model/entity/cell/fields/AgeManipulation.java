package model.entity.cell.fields;

public interface AgeManipulation extends Age {
    /**
     * a simple get.
     * @return the age
     */
    int getAge();
    /**
     * increment with a +1.
     */
    void increment();
    /**
     * 
     * @return <code>true</code> if is dead for old age.
     */
    boolean isDead();
}

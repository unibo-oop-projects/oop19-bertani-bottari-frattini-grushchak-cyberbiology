package color.filter;

/**
 *describes all possible color filters in the program.
 */
public enum Filters {
    /**
    *describes the filter that colors the cells according to their age.
    */
    AGE("Age", 0), 
    /**
    *describes the filter that colors the cells according to their energy.
    */
    ENERGY("Energy", 1), 
    /**
    *describes the filter that colors the cells according to their type of nutrition.
    */
    NUTRITION("Nutrition", 2);

    private String name;
    private int value;
    Filters(final String name, final int value) { 
        this.name = name;
        this.value = value;
    }
    public String getName() {
        return name;
    }
    public int getValue() {
        return value;
    }
}

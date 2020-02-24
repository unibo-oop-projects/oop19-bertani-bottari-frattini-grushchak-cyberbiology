package color.filter;

/**
 *describes all possible color filters in the program.
 */
public enum Filters {
    /**
    *describes the filter that colors the cells according to their age.
    */
    AGE("Age"), 
    /**
    *describes the filter that colors the cells according to their energy.
    */
    ENERGY("Energy"), 
    /**
    *describes the filter that colors the cells according to their type of nutrition.
    */
    NUTRITION("Nutrition");
    private String name;
    Filters(final String name) { 
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
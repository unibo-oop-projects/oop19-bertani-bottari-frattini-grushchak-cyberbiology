package date;

/**
 *describes the languages in which the program can be taught-in.
 */
public enum Languages {
    /**
     *describes italian.
     */
     ITALIAN("Italiano"), 
     /**
     *describes english.
     */
     ENGLISH("English");
     private String name;

     Languages(final String name) { 
         this.name = name;
     }
     public String getName() {
         return name;
     }

}

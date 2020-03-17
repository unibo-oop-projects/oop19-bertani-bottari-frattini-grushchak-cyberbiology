package data;

/**
 * Interface that manages the return of the value of the language chosen by the user.
 *
 */
public interface LanguageGet {

    /**
     * Associates to a key the corresponding string, translated into the correct language set.
     * @param key the key to the bundle you want to translate
     * @return the string translated into the language of the bundle related to the key
    */
    String getkeyofbundle(String key);

}

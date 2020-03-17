package file.data.input;

import data.Languages;
/**
 * Class that loads from file the language set for the translation of the program
 * 
 */
public interface FileGetLanguage {

    /**
     * Upload from file and return a Languages enum corresponding to that of the chosen language
     * @return an enumeration of the language chosen to translate the program
     * @exception FileNotFoundException
     * @exception IOException
     */
    Languages getLanguage();

}

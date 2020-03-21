package data;

import java.util.Locale;
import java.util.ResourceBundle;

import file.data.input.FileGetLanguage;
import file.data.input.FileGetLanguageImpl;
import file.data.input.FileSet;
import file.data.input.FileSetImpl;

/**
 * Class that handles the setting of the chosen bundle and the return of a 
 * string related to the set bundle key.
 *
 */
public class LanguageImpl implements LanguageSet, LanguageGet {

    private ResourceBundle currentbundle = null;

    @Override
    public final void setcurrentbundle(final int value) {
        FileSet f = new FileSetImpl();
        switch (Languages.getEnum(value)) {
            case ITALIAN: f.addtoFile(Languages.ITALIAN); break;
            case ENGLISH: f.addtoFile(Languages.ENGLISH); break;
            case ESPANOL: f.addtoFile(Languages.ESPANOL); break;
            default: throw new IllegalArgumentException("LINGUA NON SELEZIONATA NON ESISTE");
        }
    }

    @Override
    public final String getkeyofbundle(final String key) {
        if (currentbundle == null) {
            setLocal();
        }
        return currentbundle.getString(key);
    }

    private void setLocal() {
        FileGetLanguage f = new FileGetLanguageImpl();
        setLocale(f.getLanguage());
    }
    
    private void setLocale(Languages l) {
        switch (l) {
        case ENGLISH: 
                currentbundle = ResourceBundle.getBundle("resource.i18n" + java.io.File.separator + "Bundle", Locale.US);
                break;
        case ITALIAN:
            currentbundle = ResourceBundle.getBundle("resource.i18n" + java.io.File.separator + "Bundle", Locale.ITALIAN);
            break;
        case ESPANOL:
            currentbundle = ResourceBundle.getBundle("resource.i18n" + java.io.File.separator + "Bundle", new Locale("es", "ES"));
            break;
        default: throw new IllegalArgumentException("LINGUA NON SELEZIONATA NON ESISTE");
        }
   }

}


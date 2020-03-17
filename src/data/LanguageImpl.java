package data;

import java.util.Locale;
import java.util.ResourceBundle;

import file.data.input.FileGetLanguage;
import file.data.input.FileGetLanguageImpl;
import file.data.input.FileSet;
import file.data.input.FileSetImpl;
/**
 * Class that handles the setting of the chosen bundle and the return of a 
 * string related to the set bundle key
 *
 */
public class LanguageImpl implements LanguageSet, LanguageGet {

    private ResourceBundle currentbundle;
    private Locale local = null;

    @Override
    public final void setcurrentbundle(final int value) {
        FileSet f = new FileSetImpl();
        switch (Languages.getEnum(value)) {
            case ITALIAN: f.addtoFile(Languages.ITALIAN); break;
            case ENGLISH: f.addtoFile(Languages.ENGLISH); break;
            default: throw new IllegalArgumentException();
        }
    }

    @Override
    public final String getkeyofbundle(final String key) {
        if (local == null) {
            setLocal();
        }
        //NO    currentbundle = ResourceBundle.getBundle("Bundle", local);
        //NO    currentbundle = ResourceBundle.getBundle("resource.i18n", local);
        currentbundle = ResourceBundle.getBundle("resource.i18n.Bundle", local);
        //currentbundle = ResourceBundle.getBundle("resource.i18n/Bundle", local);
        return currentbundle.getString(key);
    }

    private void setLocal() {
        FileGetLanguage f = new FileGetLanguageImpl();
        switch (f.getLanguage()) {
        case ITALIAN: local = Locale.ITALIAN; System.out.println("SET" + local.getLanguage()); break;
        default: local = Locale.ENGLISH; System.out.println("SET" + local.getLanguage()); break;
        }
    }

}


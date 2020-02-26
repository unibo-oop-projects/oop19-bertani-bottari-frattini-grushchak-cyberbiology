package date;

import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageImpl implements LanguageSet, LanguageGet {

    private ResourceBundle currentbundle;
    private Locale local = new Locale("ENGLISH");

    public final void setcurrentbundle(final String text) {
        if (text.equals(Languages.ITALIAN.getName())) {
            local = Locale.ITALIAN;
            System.out.println(Languages.ITALIAN.getName());
        }
        if (text.equals(Languages.ENGLISH.getName())) {
            local = Locale.UK;
            System.out.println(Languages.ENGLISH.getName());
        }
    }

    @Override
    public final String getkeyofbundle(final String key) {
        currentbundle = ResourceBundle.getBundle("resource.i18n.Bundle", local);
        System.out.println(currentbundle.getString(key)+" "+local.toString());
        return currentbundle.getString(key);
    }
}


package model.genome.genes;

import java.util.Locale;
import java.util.ResourceBundle;

public class GeneDescriptor {

    public static String extractDescription(String key) {

        return ResourceBundle.getBundle("resource.i18n.Bundle", Locale.getDefault()).getString(key);
    }
}

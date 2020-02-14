package model.genome.genes;

import java.util.Locale;
import java.util.ResourceBundle;

public class GeneDescriptor {

    public static String extractDescription(String key) {

        return ResourceBundle.getBundle("model.genome.genes.resource.GeneDescription", Locale.getDefault()).getString(key);
    }
}

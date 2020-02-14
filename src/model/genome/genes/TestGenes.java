package model.genome.genes;

import static org.junit.Assert.assertEquals;

import java.util.Locale;
import java.util.ResourceBundle;

import org.junit.Test;

/**
 * 
 * Simple tests for genes.
 *
 */
public class TestGenes {

    @Test
    public void BundleTest() {
        Locale locale = Locale.US;
        ResourceBundle bundle = ResourceBundle.getBundle("model.genome.genes.resource.GeneDescription", locale);
        System.out.println(bundle.getString("Photosynthesis"));

        locale = Locale.ITALIAN;
        bundle = ResourceBundle.getBundle("model.genome.genes.resource.GeneDescription", locale);
        System.out.println(bundle.getString("Photosynthesis"));

        System.out.println(bundle.getString("lol"));
        System.out.println();

    }

    @Test
    public void GenesDescriptionTest() {
        Gene phot = new PhotosynthesisGene();
        Gene first = new FirstGen();

        Locale.setDefault(Locale.US);
        System.out.println(Locale.getDefault());
        System.out.println(phot.getDescription());
        System.out.println(first.getDescription() + "\n");

        Locale.setDefault(Locale.ITALIAN);
        System.out.println(Locale.getDefault());
        System.out.println(phot.getDescription());
        System.out.println(first.getDescription() + "\n");
    }

}

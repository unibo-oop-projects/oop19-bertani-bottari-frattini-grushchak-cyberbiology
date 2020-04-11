package view.start.world;

import controller.Start;
import controller.StartingMode;
import controller.file.data.input.FileSet;
import controller.file.data.input.FileSetImpl;
import model.language.Language;
import model.language.LanguageSet;
import model.language.Languages;
import model.world.WorldImp;

public class TestGraphicApplication {

    public static void main(final String[] args) {
        LanguageSet l = new Language();
        l.setcurrentbundle(Languages.ENGLISH);
        final FileSet setterTest = new FileSetImpl();
        setterTest.addtoFile(10, 20, 30, 40, 50, 60, 70, 2, StartingMode.RANDOM_GENOME_CELLS, (float) 0.2, (float) 0.1, (float) 0.7);

        Thread t = new Thread(new Start(new WorldImp(10, 10)));
        t.start();
    }
}

package file.data.input;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;

import data.Languages;

public class FileGetLanguageImpl implements FileGetLanguage{
    private static final URL FILE_LANGUAGE_URL = ClassLoader.getSystemResource("data/data.language.txt");
    private Languages language;
/*TO DO OR DELETE*/
    @Override
    public Languages getLanguage() {
        try (DataInputStream dstream = new DataInputStream(
                new BufferedInputStream(
                        new FileInputStream(new File(FILE_LANGUAGE_URL.getFile()))));) {
            int temp = dstream.readInt();
            System.out.println("AA:" + temp);
            language = Languages.getEnum(temp); 
            new FileSetImpl().addtoFile(language);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(language);
        return language;
    }
}

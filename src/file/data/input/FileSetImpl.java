package file.data.input;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;

public class FileSetImpl implements FileSet {

    //private static final URL FILE_URL = ClassLoader.getSystemResource("data" + File.separator + "data.user.txt");
    private static final URL FILE_URL = ClassLoader.getSystemResource("data/data.user.txt");
    private static File f = new File(FILE_URL.getFile());


    public FileSetImpl() {
        try {
            f.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public final void addtoFile(final int maxEnergy, final int maxSunLight, final int heightWorld, final int widthWorld,
            final int upDateFrame, final int colorFilter, final Optional<Float> hue) {
        try (DataOutputStream dstream = new DataOutputStream(
                new BufferedOutputStream(
                        new FileOutputStream(f)));) {
            dstream.flush();
            dstream.writeInt(maxEnergy);
            dstream.writeInt(maxSunLight);
            dstream.writeInt(heightWorld);
            dstream.writeInt(widthWorld);
            dstream.writeInt(upDateFrame);
            dstream.writeInt(colorFilter);
            if (hue.isPresent()) {
                dstream.writeFloat(hue.get());
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void addtoFile(final int maxEnergy, final int maxSunLight, final int heightWorld, final int wedthWorld,
            final int upDateFrame, final int colorFilter) {
        addtoFile(maxEnergy, maxSunLight, heightWorld, wedthWorld, upDateFrame, colorFilter, Optional.empty());
    }
}

package file.data.input;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;

import color.filter.Filters;

/**
 * Classes that manage the loading of user-set from specific files.
 *
 */
public class FileGetSettingImpl implements FileGetSetting {

    //private static final URL FILE_URL = ClassLoader.getSystemResource("data" + File.separator + "data.user.txt");
    private static final URL FILE_SETTINGS_URL = ClassLoader.getSystemResource("data/data.user.txt");
    private int maxEnergy;
    private int maxSunLight;
    private int heightWorld;
    private int widthWorld;
    private int upDateFrame;
    private int colorFilter;
    private Optional<Float> hue;

    public FileGetSettingImpl() {
        FileSet f = new FileSetImpl();
        try (DataInputStream dstream = new DataInputStream(
                new BufferedInputStream(
                        new FileInputStream(new File(FILE_SETTINGS_URL.getFile()))));) {
            maxEnergy = dstream.readInt();
            maxSunLight = dstream.readInt();
            heightWorld = dstream.readInt();
            widthWorld = dstream.readInt();
            upDateFrame = dstream.readInt();
            colorFilter = dstream.readInt();
            if (colorFilter != Filters.NUTRITION.getValue()) {
                hue = Optional.of(dstream.readFloat());
                f.addtoFile(maxEnergy, maxSunLight, heightWorld, widthWorld, upDateFrame, colorFilter, hue);
            } else {
                hue = Optional.empty();
                f.addtoFile(maxEnergy, maxSunLight, heightWorld, widthWorld, upDateFrame, colorFilter);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public final int getMaxEnery() {
        return maxEnergy;
    }

    @Override
    public final int getSunLight() {
        return maxSunLight;
    }

    @Override
    public final int getHeightWorld() {
        return heightWorld;
    }

    @Override
    public final int getWidthWorld() {
        return widthWorld;
    }

    @Override
    public final int getUpDateFrame() {
        return upDateFrame;
    }

    @Override
    public final Filters getColorFilter() {
        return Filters.getEnum(colorFilter);
    }

    @Override
    public final float getHue() {
        return hue.get();
    }

}

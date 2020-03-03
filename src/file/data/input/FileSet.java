package file.data.input;

import java.util.Optional;

public interface FileSet {

    /**
     * adds fields maxEnergy maxSunLight heightWorld wedthWorld upDateFrame colorFilterfinal to a file.
     * @param maxEnergy energy max of a cell
     * @param maxSunLight energy of Sun max
     * @param heightWorld height of World
     * @param widthWorld width of World
     * @param upDateFrame number of frames after which the graphical user interface must be updated
     * @param colorFilterfinal value of color filter
     */
    void addtoFile(int maxEnergy, int maxSunLight, int heightWorld, int widthWorld, int upDateFrame,
            int colorFilterfinal);

    /**
     * adds fields maxEnergy maxSunLight heightWorld wedthWorld upDateFrame colorFilterfinal to a file.
     * @param maxEnergy energy max of a cell
     * @param maxSunLight energy of Sun max
     * @param heightWorld height of World
     * @param widthWorld width of World
     * @param upDateFrame number of frames after which the graphical user interface must be updated
     * @param colorFilter value of color filter
     * @param hue hue of color filter
     */
    void addtoFile(int maxEnergy, int maxSunLight, int heightWorld, int widthWorld, int upDateFrame, int colorFilter,
            Optional<Float> hue);

}

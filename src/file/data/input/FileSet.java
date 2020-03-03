package file.data.input;

import java.util.Optional;

public interface FileSet {

    void addtoFile(int maxEnergy, int maxSunLight, int heightWorld, int wedthWorld, int upDateFrame,
            int colorFilterfinal, Optional<Float> hue);

}

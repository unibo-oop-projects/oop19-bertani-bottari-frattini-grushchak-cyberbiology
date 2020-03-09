package utilities;

import java.io.File;
import java.net.URL;

import javax.swing.ImageIcon;

public enum Icon {

    LOGO("image" + File.separator + "genomy.logo.png"),
    LANGUAGE("image" + File.separator + "language.icon.png"),
    SETTING("image" + File.separator + "settings.icon.png"),
    COLOR("image" + File.separator + "color.icon.png"),
    APPLICATION("image" + File.separator + "genomy.icon.png");

    private ImageIcon icon;

    Icon(final String name) { 
        URL iconURL = ClassLoader.getSystemResource(name);
        this.icon = new ImageIcon(iconURL);
    }

    public ImageIcon getIcon() {
        return icon;
    }

}

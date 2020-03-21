package view.start.world;

import java.awt.Color;
import javax.swing.JButton;

import view.menu.data.setting.AddElemValue;

/**
 * Class that implements the stop button that blocks the operation of the application
 *
 */
public class ButtonStop extends JButton implements AddElemValue<Boolean> {
    /**
     */
    private static final long serialVersionUID = 8014170244013908482L;

    public ButtonStop() {
        this.setText("STOP");
        this.addActionListener(a -> {
            this.setEnabled(false);
            this.setBackground(Color.LIGHT_GRAY);
        });
    }

    @Override
    public final JButton getElem() {
        return this;
    }

    @Override
    public final Boolean getValue() {
        return this.isEnabled();
    }

}

package view.start.world;

import java.awt.Color;
import javax.swing.JButton;

import view.menu.data.setting.AddElem;

public class ButtonStop extends JButton implements AddElem<JButton, Boolean> {
    /**
     */
    private static final long serialVersionUID = 8014170244013908482L;

    public ButtonStop() {
        this.setText("STOP");
        this.setBackground(new Color(204, 230, 255));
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

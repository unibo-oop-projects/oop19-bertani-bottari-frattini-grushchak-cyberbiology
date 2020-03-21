package view.start.world;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.menu.data.setting.AddElem;
import view.menu.data.setting.AddElemValue;

public class SecondCulumn extends JPanel implements AddElem {

    /**
     */
    private static final long serialVersionUID = 2613526913179393503L;

    public SecondCulumn(final AddElemValue<JLabel> clockPanel, final AddElem specific) {
        JPanel panel = new JPanel();
        JPanel stoppanel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(clockPanel.getElem());
        panel.add(specific.getElem());
        panel.add(stoppanel);
        this.add(panel);
    }

    @Override
    public final JPanel getElem() {
        return this;
    }

}

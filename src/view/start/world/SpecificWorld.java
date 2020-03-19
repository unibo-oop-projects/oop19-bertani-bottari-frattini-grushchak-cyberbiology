package view.start.world;

import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import data.LanguageGet;
import utilities.DimensionComponent;
import view.menu.data.setting.AddElem;

public class SpecificWorld extends JPanel implements UpdateSpecific, AddElem {

    /**
     */
    private static final long serialVersionUID = 745320494116267779L;
    private JLabel contUpdateFrame = new JLabel();
    private JLabel contCellAlive = new JLabel();
    private JLabel contCellDeath = new JLabel();

    public SpecificWorld(final LanguageGet l) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        TitledBorder titleBorder = new TitledBorder(l.getkeyofbundle("Specific"));
        panel.setPreferredSize(DimensionComponent.SPECIFIC_DISPLAY.getDimension());
        panel.setBorder(titleBorder);
        panel.add(addCont(l.getkeyofbundle("CountUpDate"), contUpdateFrame));
        panel.add(addCont(l.getkeyofbundle("CountCellAlive"), contCellAlive));
        panel.add(addCont(l.getkeyofbundle("CountCellDeath"), contCellDeath));
        this.add(panel);
    }

    @Override
    public final Component getElem() {
        return this;
    }

    @Override
    public final void updateSpecific(final int contUpdateWorld, final int contAlive, final int contDeath) {
        contUpdateFrame.setText(" " + (contUpdateWorld - 1));
        contCellAlive.setText(" " + contAlive);
        contCellDeath.setText(" " + contDeath);
    }

    private JPanel addCont(final String string, final JLabel contLabel) {
        JPanel panel = new JPanel();
        JLabel description = new JLabel(string);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(description);
        panel.add(contLabel);
        return panel;
    }

}

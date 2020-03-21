package view.start.world;

import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import data.Language;
import utilities.DimensionComponent;
import view.menu.data.setting.AddElem;

/**
 * Class that implements a panel with information about the world.
 *
 */
public class SpecificWorld extends JPanel implements UpdateSpecific, AddElem {

    /**
     */
    private static final long serialVersionUID = 745320494116267779L;
    private JLabel contUpdateFrame = new JLabel();
    private JLabel contCellAlive = new JLabel();
    private JLabel contCellDeath = new JLabel();
    private JLabel contDay = new JLabel();

    public SpecificWorld() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        TitledBorder titleBorder = new TitledBorder(Language.getkeyofbundle("Specific"));
        panel.setPreferredSize(DimensionComponent.SPECIFIC_DISPLAY.getDimension());
        panel.setBorder(titleBorder);
        panel.add(addCont(Language.getkeyofbundle("CountUpDate"), contUpdateFrame));
        panel.add(addCont(Language.getkeyofbundle("CountDay"), contDay));
        panel.add(addCont(Language.getkeyofbundle("CountCellAlive"), contCellAlive));
        panel.add(addCont(Language.getkeyofbundle("CountCellDeath"), contCellDeath));
        this.add(panel);
    }

    @Override
    public final Component getElem() {
        return this;
    }

    @Override
    public final void updateSpecific(final int contUpdateWorld, final int contDayVal, final int contAlive, final int contDeath) {
        contUpdateFrame.setText(" " + (contUpdateWorld - 1));
        contCellAlive.setText(" " + contAlive);
        contCellDeath.setText(" " + contDeath);
        contDay.setText(" " + contDayVal);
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

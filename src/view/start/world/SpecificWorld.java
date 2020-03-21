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
public class SpecificWorld extends JPanel implements UpdateSpecific, AddElem, UpDateElem {

    /**
     */
    private static final long serialVersionUID = 745320494116267779L;
    private JLabel descUpdateFrame = new JLabel(Language.getkeyofbundle("CountUpDate"));
    private JLabel contUpdateFrame = new JLabel();
    private JLabel descCellAlive = new JLabel(Language.getkeyofbundle("CountCellAlive"));
    private JLabel contCellAlive = new JLabel();
    private JLabel descCellDeath = new JLabel(Language.getkeyofbundle("CountCellDeath"));
    private JLabel contCellDeath = new JLabel();
    private JLabel descDay = new JLabel(Language.getkeyofbundle("CountDay"));
    private JLabel contDay = new JLabel();

    public SpecificWorld() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        TitledBorder titleBorder = new TitledBorder(Language.getkeyofbundle("Specific"));
        panel.setPreferredSize(DimensionComponent.SPECIFIC_DISPLAY.getDimension());
        panel.setBorder(titleBorder);
        panel.add(addCont(descUpdateFrame, contUpdateFrame));
        panel.add(addCont(descDay, contDay));
        panel.add(addCont(descCellAlive, contCellAlive));
        panel.add(addCont(descCellDeath, contCellDeath));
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

    @Override
    public final void updateElem() {
        System.out.println(Language.getkeyofbundle("CountUpDate"));
        descUpdateFrame.setText(Language.getkeyofbundle("CountUpDate"));
        descCellAlive.setText(Language.getkeyofbundle("CountCellAlive"));
        descCellDeath.setText(Language.getkeyofbundle("CountCellDeath"));
        descDay.setText(Language.getkeyofbundle("CountDay"));
    }


    private JPanel addCont(final JLabel descLabel, final JLabel contLabel) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(descLabel);
        panel.add(contLabel);
        return panel;
    }

}

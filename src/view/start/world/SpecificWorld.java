package view.start.world;

import java.awt.Component;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import data.Language;
import model.world.CellInfos;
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
    private JLabel contUpdateFrame = new JLabel();
    private JLabel contCellAlive = new JLabel();
    private JLabel contCellDeath = new JLabel();
    private JLabel contDay = new JLabel();
<<<<<<< HEAD
    private Map<String, JLabel> labels = initMap();
    private CellInfos worldInfo;
=======
    //private JLabel contAge = new JLabel();
    //private JLabel contEnergy = new JLabel();
    private final Map<String, JLabel> labels = initMap();
    //private CellInfos worldInfo;
>>>>>>> view

    /**
     * Builder that generates a JPanel and adds the strings and values that you want to display in the specifications.
     * @param worldInfo
     */
<<<<<<< HEAD
    public SpecificWorld(/*CellInfos worldInfo*/) {
=======
    public SpecificWorld(/*final CellInfos worldInfo*/) {
>>>>>>> view
        //this.worldInfo = worldInfo;
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        TitledBorder titleBorder = new TitledBorder(Language.getkeyofbundle("Specific"));
        panel.setPreferredSize(DimensionComponent.SPECIFIC_DISPLAY.getDimension());
        panel.setBorder(titleBorder);
        panel.add(addCont(labels.get("CountUpDate"), contUpdateFrame));
        panel.add(addCont(labels.get("CountDay"), contDay));
        panel.add(addCont(labels.get("CountCellAlive"), contCellAlive));
        panel.add(addCont(labels.get("CountCellDeath"), contCellDeath));
        //panel.add(addCont(labels.get("AgeMedium"), contCellAlive));
        //panel.add(addCont(labels.get("CountCellDeath"), contCellDeath));

        this.add(panel);
    }

    @Override
    public final Component getElem() {
        return this;
    }

    @Override
    public final void updateSpecific(final int contUpdateWorld, final int contDayVal, final int contAlive, final int contDeath) {
        contUpdateFrame.setText(" " + (contUpdateWorld - 1));
        //contCellAlive.setText(" " + worldInfo.getDeadCellsNumber());
        contCellAlive.setText(" " + contAlive);
        //contCellDeath.setText(" " + worldInfo.getAliveCellsNumber());
        contCellDeath.setText(" " + contDeath);
        contDay.setText(" " + contDayVal);
        //contAge.setText(" " + worldInfo.getMediumAge());
        //contEnergy.setText(" " + worldInfo.getMediumTotalEnergy());
    }

    /*@Override
    public final void updateSpecific(final int contUpdateWorld, final int contDayVal) {
        contUpdateFrame.setText(" " + (contUpdateWorld - 1));
        contCellAlive.setText(" " + worldInfo.getMediumAge());
        contCellDeath.setText(" " + worldInfo.getMediumAge());
        contDay.setText(" " + contDayVal);
        contAge.setText(" " + worldInfo.getMediumAge());
        contEnergy.setText(" " + worldInfo.getMediumTotalEnergy());
    }*/

    @Override
    public final void updateElem() {
        labels.forEach((s, jl) -> jl.setText(Language.getkeyofbundle(s)));
    }


    private JPanel addCont(final JLabel descLabel, final JLabel contLabel) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(descLabel);
        panel.add(contLabel);
        return panel;
    }

    private Map<String, JLabel> initMap() {
        Map<String, JLabel> map = new HashMap<>();
        map.put("CountUpDate", new JLabel(Language.getkeyofbundle("CountUpDate")));
        map.put("CountCellAlive", new JLabel(Language.getkeyofbundle("CountCellAlive")));
        map.put("CountCellDeath", new JLabel(Language.getkeyofbundle("CountCellDeath")));
        map.put("CountDay", new JLabel(Language.getkeyofbundle("CountDay")));
        //map.put("AgeMedium", new JLabel(Language.getkeyofbundle("AgeMedium")));
        //map.put("EnergyMedium", new JLabel(Language.getkeyofbundle("EnergyMedium")));
        return map;
    }
}

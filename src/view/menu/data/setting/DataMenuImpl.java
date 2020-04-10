package view.menu.data.setting;

import java.awt.BorderLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSeparator;

import file.data.input.FileSet;
import file.data.input.FileSetImpl;
import model.color.filter.Filters;
import model.language.Language;
import model.properties.defaultdata.CellsDefaultUtils;
import model.properties.defaultdata.DefaultDataContainer;
import model.properties.defaultdata.GenesDefaultUtils;
import model.properties.defaultdata.WorldDefaultUtils;
import model.world.initialization.StartingMode;
<<<<<<< HEAD
import model.runner.initialization.SimulationInitializator;
import utilities.Icon;
=======
>>>>>>> e900c0e12888f60c982771ebd07c0d744c7c2c95

/**
 * Class that manages a frame containing all the panels to set the values by the user.
 * Once you press the start button, call the FileSet class and upload the set data to file.
 *
 */
public class DataMenuImpl extends JFrame implements DataMenu {
    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;

    private final DefaultDataContainer<Integer> sunRangeData = GenesDefaultUtils.SUN_ENERGY;

    private final DefaultDataContainer<Integer> energyRangeData = CellsDefaultUtils.MAX_CELL_ENERGY;

    private final DefaultDataContainer<Float> sunPenetrationData = GenesDefaultUtils.SUN_PENETRATION;

    private final DefaultDataContainer<Float> mineralDepthData = GenesDefaultUtils.MINERALS_DEPTH;

    private final DefaultDataContainer<Integer> maxAgeData = CellsDefaultUtils.MAX_AGE;

    private final DefaultDataContainer<Integer> sizeGenData = CellsDefaultUtils.GENOME_SIZE;


    private AddElem menuDesc = new AddMenuDescriptrion();
    private AddElemValue<StartingMode> modProgram = new AddStartingMode(Language.getkeyofbundle("Modality"));
    private AddElemValue<Integer> maxEnergy = new AddSlider(Language.getkeyofbundle("MaxEnergy"), 
            energyRangeData.getMinimumValue(), energyRangeData.getMaximumValue(), energyRangeData.getDafaultValue());
    private AddElemValue<Integer> maxSunLight = new AddSlider(Language.getkeyofbundle("MaxSunLight"), 
            sunRangeData.getMinimumValue(), sunRangeData.getMaximumValue(), sunRangeData.getDafaultValue());
    private AddElemValue<Integer> sunPenetration = new AddSlider(Language.getkeyofbundle("SunPenetration"), 
            sunPenetrationData.getMinimumValue(), sunPenetrationData.getMaximumValue(), sunPenetrationData.getDafaultValue());
    private AddElemValue<Integer> mineralDepth = new AddSlider(Language.getkeyofbundle("MineralDepth"), 
            mineralDepthData.getMinimumValue(), mineralDepthData.getMaximumValue(), mineralDepthData.getDafaultValue());
    private AddElemValue<Integer> sizeGenoma = new AddSlider(Language.getkeyofbundle("GenomSize"), 
            sizeGenData.getMinimumValue(), sizeGenData.getMaximumValue(), sizeGenData.getDafaultValue());
    private AddElemValue<Integer> maxAge = new AddSlider(Language.getkeyofbundle("MaxAge"), 
            maxAgeData.getMinimumValue(), maxAgeData.getMaximumValue(), maxAgeData.getDafaultValue());

    private AddElemValue<Integer> worldHSize = new AddWorldSize(Language.getkeyofbundle("SizeHWorld"), WorldDefaultUtils.WORLD_HEIGHT);
    private AddElemValue<Integer> worldWSize = new AddWorldSize(Language.getkeyofbundle("SizeWWorld"), WorldDefaultUtils.WORLD_WIDTH);
    private AddElemValue<Integer> upDateview = new AddUpDateView();
    private AddElemValue<Float> colorChoose = new AddColorChoose();
    private AddElemValue<Integer> filterColor = new AddFilterColor(colorChoose);
 
    /**
     * constructor that adds all the elements to the window and sets its basic features.
     */
    public DataMenuImpl() {
        this.setIconImage(Icon.SETTING.getIcon().getImage());
        this.setTitle(Language.getkeyofbundle("TitleMenu"));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.addElem();
        this.pack();
        this.setLocationRelativeTo(null);
    }

    @Override
    public final void showDataMenu() {
        this.setVisible(true);
    }

    private void setValue() {
        FileSet f = new FileSetImpl();
        int filterValue = filterColor.getValue();

        if (filterValue != Filters.NUTRITION.getValue()) {
            f.addtoFile(maxEnergy.getValue(), maxSunLight.getValue(), sizeGenoma.getValue(), maxAge.getValue(),
                    worldHSize.getValue(), worldWSize.getValue(), upDateview.getValue(), filterValue, modProgram.getValue(),
                    (float) sunPenetration.getValue() / 100, (float) mineralDepth.getValue() / 100, colorChoose.getValue());
        } else {
            f.addtoFile(maxEnergy.getValue(), maxSunLight.getValue(), sizeGenoma.getValue(), maxAge.getValue(),
                    worldHSize.getValue(), worldWSize.getValue(), upDateview.getValue(), filterValue, modProgram.getValue(),
                    (float) sunPenetration.getValue() / 100, (float) mineralDepth.getValue() / 100);
        }
    }

    private JPanel addElem() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(menuDesc.getElem());
        panel.add(modProgram.getElem());
        panel.add(maxEnergy.getElem());
        panel.add(maxSunLight.getElem());
        panel.add(sunPenetration.getElem());
        panel.add(mineralDepth.getElem());
        panel.add(sizeGenoma.getElem());
        panel.add(maxAge.getElem());
        panel.add(worldHSize.getElem());
        panel.add(worldWSize.getElem());
        panel.add(upDateview.getElem());
        panel.add(filterColor.getElem());
        panel.add(new JSeparator());
        panel.add(startButton()); 
        return panel;
    }


    private JPanel startButton() {
        JPanel panel = new JPanel();
        JButton jb = new JButton(Language.getkeyofbundle("ButtonStart"));
        jb.addActionListener(a -> {
            setValue();
            this.dispose();
            new SimulationInitializator();
        });
        panel.add(jb);
        return panel;
    }
}

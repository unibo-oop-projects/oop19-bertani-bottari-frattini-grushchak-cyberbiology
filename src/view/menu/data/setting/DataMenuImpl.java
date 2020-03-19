package view.menu.data.setting;

import java.awt.BorderLayout;
import java.util.Optional;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.xml.crypto.Data;

import color.filter.Filters;
import controller.TempSimulationController;
import data.LanguageGet;
import data.LanguageImpl;
import file.data.input.FileSet;
import file.data.input.FileSetImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.DefaultDataContainer;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;
import utilities.DimensionComponent;
import utilities.Icon;

public class DataMenuImpl extends JFrame implements DataMenu {
    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final DefaultDataContainer<Integer> sunRange = (DefaultDataContainer<Integer>) CellsDefaultDataEnum.MAX_CELL_ENERGY.getData();
    private final DefaultDataContainer<Integer> energyRange = (DefaultDataContainer<Integer>) CellsDefaultDataEnum.MAX_CELL_ENERGY.getData();
    private LanguageGet l = new LanguageImpl();
    private AddElem menuDesc = new AddMenuDescriptrion(l);
    private AddElemValue<Integer> maxEnergy = new AddSlider(l.getkeyofbundle("MaxEnergy"), 
            energyRange.getMinimumValue().intValue(), energyRange.getMaximumValue().intValue(), energyRange.getDafaultValue().intValue());
    private AddElemValue<Integer> maxSunLight = new AddSlider(l.getkeyofbundle("MaxSunLight"), 
            sunRange.getMinimumValue().intValue(), sunRange.getMaximumValue().intValue(), sunRange.getDafaultValue().intValue());
    private AddElemValue<Integer> worldHSize = new AddWorldSize(l.getkeyofbundle("SizeHWorld"), WorldDefaultDataEnum.WORLD_HEIGHT.getData());
    private AddElemValue<Integer> worldWSize = new AddWorldSize(l.getkeyofbundle("SizeWWorld"), WorldDefaultDataEnum.WORLD_WIDTH.getData());
    private AddElemValue<Integer> upDateview = new AddUpDateView(l);
    private AddElemValue<Float> colorChoose = new AddColorChoose(l);
    private AddElemValue<Integer> filterColor = new AddFilterColor(l, colorChoose);
 
    public DataMenuImpl() {
        this.setIconImage(Icon.SETTING.getIcon().getImage());
        this.setTitle(l.getkeyofbundle("TitleMenu"));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(DimensionComponent.DATA_MENU_FRAME.getDimension());
        this.setLocationRelativeTo(null);
        this.addElem();
    }
    
    @Override
    public final void showDataMenu() {
        this.setVisible(true);
    }

    private void setValue() {
        FileSet f = new FileSetImpl();
        int filterValue = filterColor.getValue();
        if (filterValue != Filters.NUTRITION.getValue()) {
            System.out.println("CLASS:: " + colorChoose.getValue());
            f.addtoFile(maxEnergy.getValue(), maxSunLight.getValue(), worldHSize.getValue(),
                    worldWSize.getValue(), upDateview.getValue(), filterValue, Optional.of(colorChoose.getValue()));
        } else {
            f.addtoFile(maxEnergy.getValue(), maxSunLight.getValue(), worldHSize.getValue(),
                    worldWSize.getValue(), upDateview.getValue(), filterValue);
        }
    }

    private JPanel addElem() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(menuDesc.getElem());
        panel.add(maxEnergy.getElem());
        panel.add(maxSunLight.getElem());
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
        JButton jb = new JButton(l.getkeyofbundle("ButtonStart"));
        jb.addActionListener(a -> {
            setValue();
            this.dispose();
            new TempSimulationController();
        });
        panel.add(jb);
        return panel;
    }
}

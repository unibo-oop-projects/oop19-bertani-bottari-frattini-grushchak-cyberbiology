package view.menu.data.setting;

import java.awt.BorderLayout;
import java.io.File;
import java.util.Optional;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import color.filter.Filters;
import controller.TempSimulationController;
import date.LanguageGet;
import date.LanguageImpl;
import file.data.input.FileSet;
import file.data.input.FileSetImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.GenesDefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;
import utilities.DimensionComponent;
import utilities.Icon;
import view.start.world.Start;

public class DataMenuImpl extends JFrame implements DataMenu {
    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private LanguageGet l = new LanguageImpl();
    private AddElem<JPanel, Integer> menuDesc = new AddMenuDescriptrion(l);
    private AddElem<JPanel, Integer> maxEnergy = new AddSlider(l.getkeyofbundle("MaxEnergy"), 1, 100, CellsDefaultDataEnum.MAX_CELL_ENERGY.getData().getDafaultValue());
    private AddElem<JPanel, Integer> maxSunLight = new AddSlider(l.getkeyofbundle("MaxSunLight"), 1, 100, GenesDefaultDataEnum.SUN_ENERGY.getData().getDafaultValue());
    private AddElem<JPanel, Integer> worldHSize = new AddWorldSize(l.getkeyofbundle("SizeHWorld"), WorldDefaultDataEnum.WORLD_HEIGHT.getData());
    private AddElem<JPanel, Integer> worldWSize = new AddWorldSize(l.getkeyofbundle("SizeWWorld"), WorldDefaultDataEnum.WORLD_WIDTH.getData());
    private AddElem<JPanel, Integer> upDateview = new AddUpDateView(l);
    private AddElem<JFrame, Float> colorChoose = new AddColorChoose(l);
    private AddElem<JPanel, Integer> filterColor = new AddFilterColor(l, colorChoose);
 
    public DataMenuImpl() {
        this.setIconImage(Icon.SETTING.getIcon().getImage());
        this.setTitle(l.getkeyofbundle("TitleMenu"));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(DimensionComponent.DATA_MENU_FRAME.getDimension());
        this.setLocationRelativeTo(null);
        this.addElem();
    }


    private void setValue() {
        FileSet f = new FileSetImpl();
        int filterValue = filterColor.getValue();
        if (filterValue == Filters.AGE.getValue()) {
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


    @Override
    public final void showDataMenu() {
        this.setVisible(true);
    }

}

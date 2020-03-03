package view.menu.data.setting;

import java.awt.BorderLayout;
import java.util.Optional;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import color.filter.Filters;
import date.LanguageGet;
import date.LanguageImpl;
import file.data.input.FileSet;
import file.data.input.FileSetImpl;
import model.properties.defaultdata.WorldDefaultDataEnum;
import utilities.DimensionComponent;

public class DataMenuImpl extends JFrame implements DataMenu {
    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private LanguageGet l = new LanguageImpl();
    private AddElem menuDesc = new AddMenuDescriptrion(l);
    private AddElem maxEnergy = new AddSlider(l.getkeyofbundle("MaxEnergy"), 1, 100);
    private AddElem maxSunLight = new AddSlider(l.getkeyofbundle("MaxSunLight"), 1, 100);
    private AddElem worldHSize = new AddWorldSize(l.getkeyofbundle("SizeHWorld"), WorldDefaultDataEnum.WORLD_HEIGHT.getData());
    private AddElem worldWSize = new AddWorldSize(l.getkeyofbundle("SizeWWorld"), WorldDefaultDataEnum.WORLD_WIDTH.getData());
    private AddElem upDateview = new AddUpDateView(l);
    private AddElem filterColor = new AddFilterColor(l);
 
    public DataMenuImpl() {
        this.setTitle(l.getkeyofbundle("TitleMenu"));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(DimensionComponent.DATA_MENU_FRAME.getDimension());
        this.setLocationRelativeTo(null);
        this.add(addElem());
        this.showElem();
    }


    private void setValue() {
        FileSet f = new FileSetImpl();
        int filterValue = filterColor.getValue();
        if (filterValue == Filters.AGE.getValue()) {
            AddColorChoose frame = new AddColorChooseImpl(l);
            frame.showElem();
            f.addtoFile(maxEnergy.getValue(), maxSunLight.getValue(), worldHSize.getValue(),
                    worldWSize.getValue(), upDateview.getValue(), filterValue, Optional.of(frame.getHueColor()));
        } else {
            f.addtoFile(maxEnergy.getValue(), maxSunLight.getValue(), worldHSize.getValue(),
                    worldWSize.getValue(), upDateview.getValue(), filterValue);
        }
    }


    private void showElem() {
        menuDesc.showElem();
        maxEnergy.showElem();
        maxSunLight.showElem();
        worldHSize.showElem();
        worldWSize.showElem();
        upDateview .showElem();
        filterColor.showElem();
    }


    private JPanel addElem() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        this.getContentPane().add(BorderLayout.CENTER, panel);

        panel.add(menuDesc.getelem());
        panel.add(maxEnergy.getelem());
        panel.add(maxSunLight.getelem());
        panel.add(worldHSize.getelem());
        panel.add(worldWSize.getelem());
        panel.add(upDateview.getelem());
        panel.add(filterColor.getelem());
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
                                                        /*FAR PARTIRE WORDL*/
        });
        panel.add(jb);
        return panel;
    }


    @Override
    public final void showDataMenu() {
        this.setVisible(true);
    }

}

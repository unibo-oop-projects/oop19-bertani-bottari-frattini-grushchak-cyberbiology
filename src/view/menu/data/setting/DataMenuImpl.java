package view.menu.data.setting;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSeparator;

import date.LanguageGet;
import date.LanguageImpl;

public class DataMenuImpl extends JFrame implements DataMenu {
    /** 
     */
    private static final long serialVersionUID = -4256558330444585208L;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final Dimension frameSize = new Dimension(screenSize.width / 3, (int) ((int) screenSize.height / 1.3));
    private LanguageGet l = new LanguageImpl();
    private AddElem menuDesc = new AddMenuDescriptrion(l, frameSize);
    private AddElem maxEnergy = new AddSlider(l.getkeyofbundle("MaxEnergy"), 1, 100);
    private AddElem maxSunLight = new AddSlider(l.getkeyofbundle("MaxSunLight"), 1, 100);
    private AddElem worldSize = new AddWorldSize(l);
    private AddElem upDateview = new AddUpDateView(l);
    private AddElem filterColor = new AddFilterColor(l);
 
    public DataMenuImpl() {
        this.setTitle(l.getkeyofbundle("TitleMenu"));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(frameSize);
        this.setLocationRelativeTo(null);
        this.add(addElem());
        this.showElem();
    }


    private void setValue() {
        System.out.println(maxEnergy.getValue());
        System.out.println(maxSunLight.getValue());
        System.out.println(worldSize.getValue());
        System.out.println(upDateview.getValue());
        System.out.println(filterColor.getValue());
    }


    private void showElem() {
        menuDesc.showElem();
        maxEnergy.showElem();
        maxSunLight.showElem();
        worldSize.showElem();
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
        panel.add(worldSize.getelem());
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

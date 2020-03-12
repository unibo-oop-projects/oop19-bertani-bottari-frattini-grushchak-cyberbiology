package view.menu.data.setting;

import java.awt.Color;
import java.awt.Dimension;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.TempSimulationController;
import date.LanguageGet;
import model.properties.defaultdata.CellsDefaultDataEnum;
import utilities.DimensionComponent;
import utilities.Icon;
import view.start.world.Start;

public class AddColorChoose extends JFrame implements AddElem<JFrame, Float> {
    /**
     * 
     */
    private static final long serialVersionUID = -7335472278869528332L;
    private Map<JButton, Float> buttons = new HashMap<>();
    private LanguageGet l;
    private static Float hueColor = (float) 0;
    private List<JButton> control = new LinkedList<JButton>();
    private boolean checkisEnd = false;


    public AddColorChoose(final LanguageGet l) {
        this.l = l;
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(colorButton());
        panel.add(checkButton());
        this.setIconImage(Icon.COLOR.getIcon().getImage());
        this.setResizable(false);
        this.setTitle(l.getkeyofbundle("TitleColor"));
        this.add(panel);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    @Override
    public final synchronized Float getValue() {
        return hueColor;
    }

    @Override
    public final JFrame getElem() {
        this.setVisible(true);
        return this;
    }

    private JPanel colorButton() {
        final int range = 25;
        final int numberColor = CellsDefaultDataEnum.COLOR_HSB_RANGE.getData().getMaximumValue() / range;
        List<Float> hue = Stream.iterate(CellsDefaultDataEnum.COLOR_HSB_RANGE.getData().getMinimumValue(), h -> h + range)
                .limit(numberColor).map(h -> (float) h / CellsDefaultDataEnum.COLOR_HSB_RANGE.getData().getMaximumValue())
                .collect(Collectors.toList());

        JPanel panel = new JPanel();
        panel.setAlignmentX(CENTER_ALIGNMENT);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        hue.forEach(h -> {
            JButton jb = new JButton();
            jb.addActionListener(a -> {
                /*float [] hsbval = new float[3];
                Color c = jb.getBackground();
                Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), hsbval); 
                hueColor = hsbval[0];
                control.forEach(b -> b.setBackground(Color.getHSBColor(hueColor, 1, 1)));*/
                control.forEach(b -> b.setBackground(((JButton) a.getSource()).getBackground()));
            });
            jb.setBorderPainted(false);
            jb.setMaximumSize(DimensionComponent.COLOR_CHOOSE_BUTTON.getDimension());
            jb.setBackground(Color.getHSBColor(h, 1, 1));
            buttons.put(jb, h);
            panel.add(jb);
        });
        return panel;
    }

    private JPanel checkButton() {
        JPanel panel = new JPanel();
        panel.setAlignmentY(CENTER_ALIGNMENT);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(control());
        JButton confirmBotton = new JButton(l.getkeyofbundle("ButtonConfirmd"));
        confirmBotton.addActionListener(a -> {
            checkisEnd = true;
            this.dispose();
            //classe temporale
            new TempSimulationController();
//            Thread t = new Thread(new Start());
//            t.start();
        });
        confirmBotton.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(confirmBotton);

        return panel;
    }

    private JPanel control() {
        JPanel panel = new JPanel();
        panel.setAlignmentY(CENTER_ALIGNMENT);
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        for (int i = 0; i < 2; i++) {
            control.add(new JButton());
            control.get(i).setPreferredSize(DimensionComponent.CONTROL_COLOR_BUTTON.getDimension());
            System.out.println("COLOR IN: " + hueColor);
            control.get(i).setBackground(Color.getHSBColor(hueColor, 1, 1));
            control.get(i).setEnabled(false);
            control.get(i).setBorderPainted(false);
        }
        panel.add(control.get(0));
        panel.add(new JLabel("  " + l.getkeyofbundle("ConfirmdMex") + "  "));
        panel.add(control.get(1));
        return panel;
    }
}


package view.start.world;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import color.filter.Filters;
import data.Language;
import data.Languages;
import model.world.World;
import utilities.DimensionComponent;
import utilities.Icon;
import view.clock.ViewClock;
import view.menu.data.setting.AddElem;
import view.menu.data.setting.AddElemValue;
import view.menu.data.setting.AddFilterColor;
import view.menu.language.ButtonLanguage;

/**
 * Class that implements the main program window with world, clock and world specifications, 
 * and a menu to change the language settings.
 */
public class ApplicationFrameImpl implements ApplicationFrame {

    private AddElemValue<Boolean> stop = new ButtonStop();
    private AddElem world;
    private AddElem specific = new SpecificWorld();
    private AddElemValue<JLabel> clockPanel = new ViewClock();
    private JFrame startFrame = new JFrame();

    public ApplicationFrameImpl(final World worldImpl) {
        world = new ViewWorldImpl(worldImpl);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setAlignmentY(Component.TOP_ALIGNMENT);
        panel.add(world.getElem());
        panel.add(otherPanel());
        panel.add(new ChangeDate((ViewWorldImpl) world, (SpecificWorld) specific, (ViewClock) clockPanel).getElem());
        startFrame.add(panel);
        startFrame.setIconImage(Icon.APPLICATION.getIcon().getImage());
        startFrame.setTitle("GENOMY");
        startFrame.pack();
        startFrame.setLocationRelativeTo(null);
    }

    @Override
    public final UpdateWorld getWorld() {
        return (UpdateWorld) world;
    }

    @Override
    public final AddElemValue<Boolean> getButton() {
        return stop;
    }

    @Override
    public final AddElemValue<JLabel> getClockView() {
        return clockPanel;
    }

    @Override
    public final void show() {
        startFrame.setVisible(true);
    }

    @Override
    public final UpdateSpecific getSpecific() {
        return (UpdateSpecific) specific;
    }

    private JPanel otherPanel() {
        JPanel panel = new JPanel();
        JPanel stopanel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(clockPanel.getElem());
        stopanel.add(stop.getElem());
        panel.add(specific.getElem());
        panel.add(stopanel);
        return panel;
    }

}

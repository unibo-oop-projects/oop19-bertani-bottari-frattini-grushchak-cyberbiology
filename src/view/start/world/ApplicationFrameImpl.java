package view.start.world;

import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import data.Language;
import data.Languages;
import model.world.World;
import utilities.Icon;
import view.clock.ViewClock;
import view.menu.data.setting.AddElem;
import view.menu.data.setting.AddElemValue;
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
    private AddElemValue<Languages> buttonLanguage = new ButtonLanguage();
    private JFrame startFrame = new JFrame();

    public ApplicationFrameImpl(final World worldImpl) {
        world = new ViewWorldImpl(worldImpl);
        JPanel allpanel = new JPanel();
        allpanel.setAlignmentY(Component.CENTER_ALIGNMENT);
        allpanel.setLayout(new BoxLayout(allpanel, BoxLayout.Y_AXIS));
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(world.getElem());
        panel.add(otherPanel());
        allpanel.add(panel);
        allpanel.add(buttonLanguage());
        startFrame.add(allpanel);
        startFrame.setIconImage(Icon.APPLICATION.getIcon().getImage());
        startFrame.setTitle("GENOMY");
        startFrame.pack();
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
        panel.add(specific.getElem());
        stopanel.add(stop.getElem());
        panel.add(stopanel);
        return panel;
    }

    private JPanel buttonLanguage() {
        JPanel btpanel = (JPanel) buttonLanguage.getElem();
        btpanel.setAlignmentY(Component.CENTER_ALIGNMENT);
        btpanel.setLayout(new BoxLayout(btpanel, BoxLayout.X_AXIS));

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createLoweredBevelBorder());
        panel.setAlignmentY(Component.CENTER_ALIGNMENT);

        panel.add(btpanel);
        JButton jb = new JButton("Click");
        jb.addActionListener(a -> {
            Language.setLocale(buttonLanguage.getValue());
            ((ViewClock) clockPanel).updateElem();
            ((SpecificWorld) specific).updateElem();
        });
        panel.add(jb);
        return panel;
    }

}

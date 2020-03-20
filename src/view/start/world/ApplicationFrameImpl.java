package view.start.world;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.TurnOver;
import data.LanguageGet;
import data.LanguageImpl;
import model.world.World;
import utilities.Icon;
import view.clock.ViewClock;
import view.menu.data.setting.AddElem;
import view.menu.data.setting.AddElemValue;

/**
 * Class that implements the main window of the program with the world, clock and world specifications.
 *
 */
public class ApplicationFrameImpl implements ApplicationFrame {

    private LanguageGet l = new LanguageImpl();
    private AddElemValue<Boolean> stop = new ButtonStop();
    private AddElem world;
    private AddElem specific = new SpecificWorld(l);
    private AddElemValue<JLabel> clockPanel = new ViewClock(l);
    private JFrame startFrame = new JFrame();

    public ApplicationFrameImpl(final World worldImpl) {
        world = new ViewWorldImpl(worldImpl);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(world.getElem());
        panel.add(otherPanel());
        startFrame.add(panel);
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
        JPanel stoppanel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(clockPanel.getElem());
        panel.add(specific.getElem());
        stoppanel.add(stop.getElem());
        panel.add(stoppanel);
        return panel;
    }

}

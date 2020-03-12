package view.start.world;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.world.World;
import utilities.Icon;
import view.clock.ViewClock;
import view.menu.data.setting.AddElem;

public class ApplicationFrameImpl implements ApplicationFrame {

    private AddElem<JButton, Boolean> stop = new ButtonStop();
    private AddElem<JPanel, Integer> world;
    private AddElem<JPanel, JLabel> clockPanel = new ViewClock();
    private JFrame startFrame = new JFrame();

    public ApplicationFrameImpl(World worldImpl) {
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
    public final ViewWorld getWorld() {
        return (ViewWorld) world;
    }

    @Override
    public final AddElem<JButton, Boolean> getButton() {
        return stop;
    }

    @Override
    public final AddElem<JPanel, JLabel> getClockView() {
        return clockPanel;
    }

    @Override
    public final void show() {
        startFrame.setVisible(true);
    }

    private JPanel otherPanel() {
        JPanel panel = new JPanel();
        JPanel stoppanel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(clockPanel.getElem());
        stoppanel.add(stop.getElem());
        panel.add(stoppanel);
        return panel;
    }


}

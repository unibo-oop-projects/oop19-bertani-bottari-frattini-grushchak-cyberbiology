package view.start.world;

import java.io.File;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.clock.ViewClock;
import view.menu.data.setting.AddElem;

public class ApplicationFrameImpl implements ApplicationFrame {

    private AddElem<JButton, Boolean> stop = new ButtonStop();
    private AddElem<JPanel, Integer> world = new ViewWorldImpl();
    private AddElem<JPanel, JLabel> clockPanel = new ViewClock();
    private JFrame startFrame = new JFrame();

    public ApplicationFrameImpl() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(world.getElem());
        panel.add(otherPanel());
        startFrame.add(panel);
        final ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("image" + File.separator + "genomy.icon.png"));
        startFrame.setIconImage(icon.getImage());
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

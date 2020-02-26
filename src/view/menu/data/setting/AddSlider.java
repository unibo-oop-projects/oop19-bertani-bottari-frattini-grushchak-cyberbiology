package view.menu.data.setting;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import date.LanguageGet;

public class AddSlider extends JPanel {

    /*
     */
    private static final long serialVersionUID = -3677584699835834509L;
    private JSlider slider;
    private final JLabel text = new JLabel("" + 1);

    public AddSlider(String string, int min, int max) {
        System.out.println("inizio");
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        System.out.println("inizio");
        this.add(text(string));
        System.out.println("testo");
        this.add(setSlicer(min, max));
        System.out.println("slicer");
        this.add(new JSeparator());
        System.out.println("separatore");
    }

    private JSlider setSlicer(final int min, final int max) {
        slider = new JSlider(min, max);
        slider.setPaintTrack(true); 
        slider.setPaintTicks(true);
                                                    /*CAMBIARE MAGIC NUMBER CON ENUM*/
        slider.setMajorTickSpacing(max/2); 
        slider.setMinorTickSpacing(max/4);
        text.setText("" + slider.getValue());


        slider.addChangeListener(new ChangeListener() {
            public void stateChanged(final ChangeEvent e) {
                text.setText("" + slider.getValue());
            }
        });
        return slider;
    }

    private JPanel text(final String string) {
        final JPanel textpanel = new JPanel();
        textpanel.setLayout(new BoxLayout(textpanel, BoxLayout.X_AXIS));

        textpanel.add(new JLabel(string));
        textpanel.add(text);

        return textpanel;
    }
}

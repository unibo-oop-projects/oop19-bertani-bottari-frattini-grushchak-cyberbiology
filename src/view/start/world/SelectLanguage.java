package view.start.world;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.JComboBox;
import javax.swing.JPanel;

import data.Language;
import data.LanguageSet;
import data.Languages;
import view.menu.data.setting.AddElem;

public class SelectLanguage extends JPanel implements AddElem {
    /**
     */
    private static final long serialVersionUID = -734479660965957384L;

    public SelectLanguage() {
        final JPanel panel = new JPanel();
        JComboBox<String> combo = new JComboBox<>();
        Arrays.asList(Languages.values()).forEach(language -> combo.addItem(language.getName()));
        panel.add(combo);
        combo.setSelectedItem(Language.getCurrentLanguage().getName());
        combo.addActionListener(new ActionListener() {
            public void actionPerformed(final ActionEvent event) {
                System.out.println("SET LANGUAGE");
                Language.setLocale(Languages.getEnum(combo.getSelectedItem().toString()));
            }
        });
        this.add(panel);
    }

    @Override
    public final JPanel getElem() {
        return this;
    }
}

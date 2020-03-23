package view.start.world;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import color.filter.Filters;
import data.Language;
import data.Languages;
import utilities.DimensionComponent;
import view.clock.ViewClock;
import view.menu.data.setting.AddElem;
import view.menu.data.setting.AddElemValue;
import view.menu.language.ButtonLanguage;

public class ChangeDate extends JPanel implements AddElem {

    /**
     */
    private static final long serialVersionUID = -6659193328896165020L;
    private JLabel changeLangDesc = new JLabel(Language.getkeyofbundle("ChangeL"));
    private JLabel changeFiltDesc = new JLabel(Language.getkeyofbundle("ChangeF"));
    private final Map<JButton, Filters> filters = new HashMap<>();
    private JButton jb = new JButton(Language.getkeyofbundle("Confirm"));

    public ChangeDate(final ViewWorldImpl world, final SpecificWorld specific, ViewClock clockPanel) {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setAlignmentY(Component.BOTTOM_ALIGNMENT);
        this.add(changeLanguage(specific, clockPanel));
        this.add(changeFilter(world));
    }

    @Override
    public final JPanel getElem() {
        return this;
    }


    private JPanel changeFilter(final ViewWorldImpl world) {
        final JPanel panel = new JPanel(new GridLayout(Filters.values().length + 1, 1));
        panel.setBorder(BorderFactory.createLoweredBevelBorder());
        panel.setMaximumSize(DimensionComponent.CHANGED_FILTER.getDimension());
        panel.add(changeFiltDesc);
        Arrays.asList(Filters.values()).forEach(filter -> {
            JButton jb = new JButton(Language.getkeyofbundle(filter.getName()));
            panel.add(jb);
            filters.put(jb, filter);
            jb.addActionListener(a -> world.updateFilter(filters.get(a.getSource()).getName()));
        });
        return panel;
    }

    private void updateNameFilter() {
        filters.forEach((jb, f) -> {
            jb.setText(Language.getkeyofbundle(f.getName()));
        });
    }

    private JPanel changeLanguage(final SpecificWorld specific, final ViewClock clockPanel) {
        AddElemValue<Languages> buttonLanguage = new ButtonLanguage();
        JPanel panel = new JPanel();
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createLoweredBevelBorder());
        JPanel btpanel = (JPanel) buttonLanguage.getElem();

        btpanel.setLayout(new BoxLayout(btpanel, BoxLayout.Y_AXIS));

        jb.setAlignmentX(Component.CENTER_ALIGNMENT);
        jb.addActionListener(a -> {
            Language.setLocale(buttonLanguage.getValue());
            clockPanel.updateElem();
            specific.updateElem();
            changeLangDesc.setText(Language.getkeyofbundle("ChangeL"));
            changeFiltDesc.setText(Language.getkeyofbundle("ChangeF"));
            updateNameFilter();
            jb.setText(Language.getkeyofbundle("Confirm"));
        });

        changeLangDesc.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(changeLangDesc);
        panel.add(btpanel);
        panel.add(jb);
        panel.setPreferredSize(DimensionComponent.CHANGED_LANGUAGE.getDimension());
        return panel;
    }

}

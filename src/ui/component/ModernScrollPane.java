package ui.component;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Modern JScrollPane
 */
public class ModernScrollPane extends JScrollPane {

    public ModernScrollPane(JComponent component){

        super(component);

        setBorder(new EmptyBorder(0,0,0,0));

        getVerticalScrollBar().setUnitIncrement(16);

        setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

    }

}
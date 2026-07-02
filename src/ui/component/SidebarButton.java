package ui.component;

import util.AppColors;
import util.AppFonts;

import javax.swing.*;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * Sidebar Navigation Button
 * ------------------------------------------------------------
 */
public class SidebarButton extends JButton {

    private boolean selected = false;

    public SidebarButton(String text) {

        super(text);

        setHorizontalAlignment(SwingConstants.LEFT);

        setFont(AppFonts.NORMAL);

        setForeground(Color.WHITE);

        setFocusPainted(false);

        setBorderPainted(false);

        setContentAreaFilled(false);

        setOpaque(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setBorder(BorderFactory.createEmptyBorder(
                12,
                20,
                12,
                10
        ));

    }

    public void setSelected(boolean selected) {

        this.selected = selected;

        repaint();

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        if (selected) {

            g2.setColor(AppColors.PRIMARY);

            g2.fillRoundRect(
                    5,
                    3,
                    getWidth() - 10,
                    getHeight() - 6,
                    12,
                    12
            );

        }

        super.paintComponent(g2);

        g2.dispose();

    }

}
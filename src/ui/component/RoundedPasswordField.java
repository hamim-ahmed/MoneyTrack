package ui.component;

import util.AppColors;
import util.AppFonts;

import javax.swing.*;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Modern rounded password field.
 * ------------------------------------------------------------
 */
public class RoundedPasswordField extends JPasswordField {

    private boolean focused = false;

    public RoundedPasswordField(int columns) {

        super(columns);

        setFont(AppFonts.NORMAL);
        setForeground(AppColors.TEXT_PRIMARY);
        setCaretColor(AppColors.PRIMARY);

        setOpaque(false);

        setBorder(BorderFactory.createEmptyBorder(
                10,
                15,
                10,
                15
        ));

        addFocusListener(new java.awt.event.FocusAdapter() {

            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                focused = true;
                repaint();
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                focused = false;
                repaint();
            }

        });

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(Color.WHITE);

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                18,
                18
        );

        super.paintComponent(g2);

        g2.dispose();

    }

    @Override
    protected void paintBorder(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setStroke(new BasicStroke(2f));

        if (focused) {
            g2.setColor(AppColors.PRIMARY);
        } else {
            g2.setColor(AppColors.BORDER);
        }

        g2.drawRoundRect(
                1,
                1,
                getWidth() - 3,
                getHeight() - 3,
                18,
                18
        );

        g2.dispose();

    }

}
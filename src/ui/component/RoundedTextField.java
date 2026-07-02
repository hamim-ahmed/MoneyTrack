package ui.component;

import util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Rounded Text Field
 * ------------------------------------------------------------
 */
public class RoundedTextField extends JTextField {

    private final int cornerRadius = 18;

    public RoundedTextField(int columns) {

        super(columns);

        setOpaque(false);

        setFont(new Font("Segoe UI", Font.PLAIN, 15));

        setForeground(AppColors.TEXT_PRIMARY);

        setCaretColor(AppColors.PRIMARY);

        setBorder(new EmptyBorder(
                10,
                15,
                10,
                15
        ));

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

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
                cornerRadius,
                cornerRadius
        );

        super.paintComponent(g2);

        g2.dispose();

    }

    @Override
    protected void paintBorder(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(AppColors.BORDER);

        g2.drawRoundRect(
                0,
                0,
                getWidth() - 1,
                getHeight() - 1,
                cornerRadius,
                cornerRadius
        );

        g2.dispose();

    }

}
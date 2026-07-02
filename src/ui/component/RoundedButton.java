package ui.component;

import util.AppColors;
import util.AppFonts;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {

    private Color backgroundColor;
    private Color hoverColor;
    private Color currentColor;

    public RoundedButton(String text) {
        super(text);

        backgroundColor = AppColors.PRIMARY;
        hoverColor = backgroundColor.brighter();
        currentColor = backgroundColor;

        setFont(AppFonts.BUTTON);
        setForeground(Color.WHITE);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(180, 42));

        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                currentColor = hoverColor;
                repaint();
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                currentColor = backgroundColor;
                repaint();
            }
        });
    }

    public void setButtonColor(Color color) {
        backgroundColor = color;
        hoverColor = color.brighter();
        currentColor = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(currentColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        super.paintComponent(g2);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(currentColor.darker());
        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
        g2.dispose();
    }
}

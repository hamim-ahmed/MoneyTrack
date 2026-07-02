package ui.component;

import util.AppColors;
import util.AppFonts;

import javax.swing.*;
import java.awt.*;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Dashboard Summary Card
 * ------------------------------------------------------------
 */
public class DashboardCard extends JPanel {

    private final JLabel titleLabel;
    private final JLabel valueLabel;

    public DashboardCard(String title, String value, Color accentColor) {

        setLayout(new BorderLayout());

        setBackground(AppColors.CARD);

        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppColors.BORDER),
                BorderFactory.createEmptyBorder(20,20,20,20)
        ));

        titleLabel = new JLabel(title);
        titleLabel.setFont(AppFonts.NORMAL);
        titleLabel.setForeground(AppColors.TEXT_SECONDARY);

        valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(accentColor);

        add(titleLabel, BorderLayout.NORTH);
        add(valueLabel, BorderLayout.CENTER);

        setPreferredSize(new Dimension(240,120));
    }

    public void setValue(String value){
        valueLabel.setText(value);
    }

}

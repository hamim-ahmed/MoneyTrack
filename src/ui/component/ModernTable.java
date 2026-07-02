package ui.component;

import util.AppColors;
import util.AppFonts;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Modern JTable
 * ------------------------------------------------------------
 */
public class ModernTable extends JTable {

    public ModernTable() {

        setRowHeight(35);

        setShowGrid(false);

        setIntercellSpacing(new Dimension(0, 0));

        setFont(AppFonts.NORMAL);

        setSelectionBackground(AppColors.PRIMARY);

        setSelectionForeground(Color.WHITE);

        //==========================================================
        // Center Align Table Cells
        //==========================================================

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        setDefaultRenderer(
                Object.class,
                centerRenderer
        );

        JTableHeader header = getTableHeader();

        header.setReorderingAllowed(false);

        header.setPreferredSize(new Dimension(0, 40));

        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                        table,
                        value,
                        isSelected,
                        hasFocus,
                        row,
                        column
                );

                label.setBackground(AppColors.SIDEBAR);

                label.setForeground(Color.WHITE);

                label.setFont(new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                ));

                label.setHorizontalAlignment(SwingConstants.CENTER);

                label.setBorder(
                        BorderFactory.createMatteBorder(
                                0,
                                0,
                                1,
                                1,
                                new Color(60, 70, 90)
                        )
                );

                return label;
            }

        });

    }

}
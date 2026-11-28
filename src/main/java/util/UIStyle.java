
package com.clothingstore.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import javax.swing.*;
import javax.swing.table.JTableHeader;

public class UIStyle {
    
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 800;

    // COMMON SPACING
    public static final int PADDING = 20;
    public static final int COMPONENT_GAP = 10;
    

    // 1. Application Colors
    

    public static final Color PRIMARY =
            new Color(20, 50, 90);

    public static final Color SECONDARY =
            new Color(70, 100, 140);

    public static final Color BACKGROUND =
            new Color(240, 243, 248);

    public static final Color WHITE =
            Color.WHITE;

    public static final Color TEXT =
            new Color(40, 40, 40);

    public static final Color BORDER =
            new Color(210, 215, 225);

    public static final Color SUCCESS =
            new Color(40, 150, 90);

    public static final Color WARNING =
            new Color(230, 160, 40);

    public static final Color DANGER =
            new Color(200, 60, 60);
    
    // 2. Application Fonts
    

    public static final Font TITLE_FONT =
            new Font("Arial", Font.BOLD, 25);

    public static final Font SUBTITLE_FONT =
            new Font("Arial", Font.BOLD, 18);

    public static final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 15);

    public static final Font LABEL_FONT =
            new Font("Arial", Font.BOLD, 14);

    public static final Font BUTTON_FONT =
            new Font("Arial", Font.BOLD, 15);
    // 3. Button Styles
    

    public static void styleButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(PRIMARY);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleSecondaryButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(PRIMARY);
        button.setBackground(WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleDangerButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(DANGER);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleSuccessButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(SUCCESS);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // 4. Text Field Styles

    public static void styleTextField(JTextField field) {

        field.setFont(NORMAL_FONT);
        field.setForeground(TEXT);
    }

    public static void stylePasswordField(JPasswordField field) {

        field.setFont(NORMAL_FONT);
        field.setForeground(TEXT);
    }


    // 5. Label Styles
    
    public static void styleTitle(JLabel label) {

        label.setFont(TITLE_FONT);
        label.setForeground(PRIMARY);
        label.setHorizontalAlignment(
                SwingConstants.CENTER);
    }

    public static void styleSubtitle(JLabel label) {

        label.setFont(SUBTITLE_FONT);
        label.setForeground(SECONDARY);
    }

    public static void styleLabel(JLabel label) {

        label.setFont(LABEL_FONT);
        label.setForeground(TEXT);
    }
    // 6. Panel Style
    

    public static void stylePanel(JPanel panel) {

        panel.setBackground(WHITE);
    }

    // 7. ComboBox Style
    

    public static void styleComboBox(JComboBox<?> comboBox) {

        comboBox.setFont(NORMAL_FONT);
        comboBox.setBackground(WHITE);
        comboBox.setForeground(TEXT);
    }

    // 8. Table Style


    public static void styleTable(JTable table) {

        table.setFont(NORMAL_FONT);
        table.setRowHeight(30);

        table.setForeground(TEXT);
        table.setBackground(WHITE);

        table.setGridColor(BORDER);
        table.setSelectionBackground(SECONDARY);
        table.setSelectionForeground(WHITE);

        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();

        header.setFont(LABEL_FONT);
        header.setBackground(PRIMARY);
        header.setForeground(WHITE);
    }
}

package com.clothingstore.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import javax.swing.*;
import javax.swing.table.JTableHeader;

/**
 * Provides reusable styles for the graphical user interface.
 * Defines application colors, fonts, and styling methods
 * for buttons, text fields, labels, panels, combo boxes, and tables.
 *
 * @author Najah
 */
public class UIStyle {

    // 1. Application Colors

    /** Primary color used throughout the application. */
    public static final Color PRIMARY =
            new Color(20, 50, 90);

    /** Secondary color used for additional UI elements. */
    public static final Color SECONDARY =
            new Color(70, 100, 140);

    /** Default background color of the application. */
    public static final Color BACKGROUND =
            new Color(240, 243, 248);

    /** White color used for backgrounds and text. */
    public static final Color WHITE =
            Color.WHITE;

    /** Default text color used in the application. */
    public static final Color TEXT =
            new Color(40, 40, 40);

    /** Border color used for UI components. */
    public static final Color BORDER =
            new Color(210, 215, 225);

    /** Color used to indicate successful operations. */
    public static final Color SUCCESS =
            new Color(40, 150, 90);

    /** Color used to indicate warnings. */
    public static final Color WARNING =
            new Color(230, 160, 40);

    /** Color used to indicate dangerous or error operations. */
    public static final Color DANGER =
            new Color(200, 60, 60);

    // 2. Application Fonts

    /** Font used for main titles. */
    public static final Font TITLE_FONT =
            new Font("Arial", Font.BOLD, 25);

    /** Font used for subtitles. */
    public static final Font SUBTITLE_FONT =
            new Font("Arial", Font.BOLD, 18);

    /** Standard font used for normal text. */
    public static final Font NORMAL_FONT =
            new Font("Arial", Font.PLAIN, 15);

    /** Font used for labels. */
    public static final Font LABEL_FONT =
            new Font("Arial", Font.BOLD, 14);

    /** Font used for buttons. */
    public static final Font BUTTON_FONT =
            new Font("Arial", Font.BOLD, 15);

    // 3. Button Styles

    /**
     * Applies the primary style to a button.
     *
     * @param button the button to be styled
     */
    public static void styleButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(PRIMARY);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Applies the secondary style to a button.
     *
     * @param button the button to be styled
     */
    public static void styleSecondaryButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(PRIMARY);
        button.setBackground(WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Applies the danger style to a button.
     *
     * @param button the button to be styled
     */
    public static void styleDangerButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(DANGER);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Applies the success style to a button.
     *
     * @param button the button to be styled
     */
    public static void styleSuccessButton(JButton button) {

        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(SUCCESS);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // 4. Text Field Styles

    /**
     * Applies the standard text style to a text field.
     *
     * @param field the text field to be styled
     */
    public static void styleTextField(JTextField field) {

        field.setFont(NORMAL_FONT);
        field.setForeground(TEXT);
    }

    /**
     * Applies the standard text style to a password field.
     *
     * @param field the password field to be styled
     */
    public static void stylePasswordField(JPasswordField field) {

        field.setFont(NORMAL_FONT);
        field.setForeground(TEXT);
    }

    // 5. Label Styles

    /**
     * Applies the title style to a label.
     *
     * @param label the label to be styled
     */
    public static void styleTitle(JLabel label) {

        label.setFont(TITLE_FONT);
        label.setForeground(PRIMARY);
        label.setHorizontalAlignment(
                SwingConstants.CENTER);
    }

    /**
     * Applies the subtitle style to a label.
     *
     * @param label the label to be styled
     */
    public static void styleSubtitle(JLabel label) {

        label.setFont(SUBTITLE_FONT);
        label.setForeground(SECONDARY);
    }

    /**
     * Applies the standard label style.
     *
     * @param label the label to be styled
     */
    public static void styleLabel(JLabel label) {

        label.setFont(LABEL_FONT);
        label.setForeground(TEXT);
    }

    // 6. Panel Style

    /**
     * Applies the default background style to a panel.
     *
     * @param panel the panel to be styled
     */
    public static void stylePanel(JPanel panel) {

        panel.setBackground(WHITE);
    }

    // 7. ComboBox Style

    /**
     * Applies the standard style to a combo box.
     *
     * @param comboBox the combo box to be styled
     */
    public static void styleComboBox(JComboBox<?> comboBox) {

        comboBox.setFont(NORMAL_FONT);
        comboBox.setBackground(WHITE);
        comboBox.setForeground(TEXT);
    }

    // 8. Table Style

    /**
     * Applies the standard style to a table and its header.
     *
     * @param table the table to be styled
     */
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
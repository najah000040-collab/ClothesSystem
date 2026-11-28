
package com.clothingstore.gui;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;

public class LoginCard extends JPanel {

    // DEFAULT SETTINGS

    private static final int COMPONENT_GAP = 12;


    // CONSTRUCTOR

    public LoginCard(int width, int height, int padding) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        setPreferredSize(new Dimension(width, height));

        setBorder(
                BorderFactory.createEmptyBorder(
                        padding,
                        padding,
                        padding,
                        padding
                )
        );

        setOpaque(false);
    }


    // ADD COMPONENT WITH DEFAULT SPACING

    public void addItem(JComponent component) {

        addItem(component, COMPONENT_GAP);
    }


    // ADD COMPONENT WITH CUSTOM SPACING

    public void addItem(JComponent component, int gap) {

        component.setAlignmentX(JComponent.CENTER_ALIGNMENT);

        if (gap > 0) {
            add(Box.createVerticalStrut(gap));
        }

        add(component);
    }


    // ADD SPACE BETWEEN COMPONENTS

    public void addSpace(int height) {

        add(Box.createVerticalStrut(height));
    }


    // REFRESH LAYOUT

    public void refreshCard() {

        revalidate();
        repaint();
    }

}

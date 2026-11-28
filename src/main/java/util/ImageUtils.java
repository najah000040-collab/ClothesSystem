
package com.clothingstore.util;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Image;
import java.awt.Component;
import java.io.File;

public class ImageUtils {

    
public static JLabel createImage(
        String imageName,
        int width,
        int height,
        int horizontalAlignment,
        int verticalAlignment) {

    String currentPath = System.getProperty("user.dir");

    String imagePath = currentPath
            + "/src/main/resources/" + imageName;

    File file = new File(imagePath);

    if (!file.exists()) {
        System.out.println("Image not found: " + imagePath);
        return new JLabel();
    }

    ImageIcon icon = new ImageIcon(imagePath);

    int originalWidth = icon.getIconWidth();
    int originalHeight = icon.getIconHeight();

    double scale = Math.min(
            (double) width / originalWidth,
            (double) height / originalHeight
    );

    int newWidth = (int) (originalWidth * scale);
    int newHeight = (int) (originalHeight * scale);

    Image resizedImage = icon.getImage().getScaledInstance(
            newWidth,
            newHeight,
            Image.SCALE_SMOOTH
    );

    JLabel label = new JLabel(new ImageIcon(resizedImage));

    label.setHorizontalAlignment(horizontalAlignment);
    label.setVerticalAlignment(verticalAlignment);

    return label;
}

}

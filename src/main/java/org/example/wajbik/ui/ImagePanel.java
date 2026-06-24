package org.example.wajbik.ui;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class ImagePanel extends JPanel {

    private BufferedImage image;

    public ImagePanel() {
        setDoubleBuffered(true);
    }

    public void setImage(BufferedImage image) {
        this.image = image;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (image == null) {
            g.drawString("No image loaded", 20, 20);
            return;
        }

        g.drawImage(image, 0, 0, null);
    }
}
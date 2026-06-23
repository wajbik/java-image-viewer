
package org.example.wajbik.ui;

import javax.swing.JPanel;
import java.awt.Graphics;

public class ImagePanel extends JPanel {

    public ImagePanel() {
        setDoubleBuffered(true); // smoother rendering later
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Placeholder (we will draw images here later)
        g.drawString("No image loaded", 20, 20);
    }
}
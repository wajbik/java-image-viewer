package org.example.wajbik.ui;

import javax.swing.JFrame;

public class MainFrame {

    private final JFrame frame;

    public MainFrame() {
        frame = new JFrame("Java Image Viewer");

        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // IMPORTANT: keep UI empty for now (safe baseline)
        frame.setContentPane(new ImagePanel());
    }

    public void show() {
        frame.setVisible(true);
    }
}
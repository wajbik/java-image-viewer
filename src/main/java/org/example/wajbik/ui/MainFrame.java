package org.example.wajbik.ui;

import org.example.wajbik.service.ImageLoader;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class MainFrame {

    private final JFrame frame;
    private final ImagePanel imagePanel;
    private final ImageLoader imageLoader;

    public MainFrame() {

        frame = new JFrame("Java Image Viewer");
        imagePanel = new ImagePanel();
        imageLoader = new ImageLoader();

        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setContentPane(imagePanel);

        createMenu();
    }

    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");

        JMenuItem openItem = new JMenuItem("Open");

        openItem.addActionListener(e -> openImage());

        fileMenu.add(openItem);
        menuBar.add(fileMenu);

        frame.setJMenuBar(menuBar);
    }

    private void openImage() {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(frame);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {

            BufferedImage image =
                    imageLoader.load(
                            chooser.getSelectedFile().toPath()
                    );

            imagePanel.setImage(image);

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    frame,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void show() {
        frame.setVisible(true);
    }
}
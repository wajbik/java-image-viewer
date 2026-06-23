package org.example.wajbik;

import org.example.wajbik.ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // All Swing apps must run on EDT (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            new MainFrame().show();
        });
    }
}
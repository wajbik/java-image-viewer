package org.example.wajbik;

import org.example.wajbik.ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MainFrame().show();
        });
    }
}
package com.gamemanager;

public class GameManager {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {
            new MenuVIEW().setVisible(true);
        });

    }
}
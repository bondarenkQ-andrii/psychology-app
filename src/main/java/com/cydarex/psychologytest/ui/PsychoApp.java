package com.cydarex.psychologytest.ui;

import javax.swing.*;

class PsychoApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> CardManager.getInstance().startApp());
    }
}
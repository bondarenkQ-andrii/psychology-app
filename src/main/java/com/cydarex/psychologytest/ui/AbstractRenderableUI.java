// AbstractRenderableUI.java
package com.cydarex.psychologytest.ui;

import javax.swing.*;
import java.io.Serial;

/**
 * Базовый абстрактный класс для всех UI-панелей, предоставляет шаблон инициализации.
 */
public abstract class AbstractRenderableUI extends JPanel implements Renderable {
    @Serial
    private static final long serialVersionUID = 1L;

    public AbstractRenderableUI() {
        setLayout(null);
    }

    @Override
    public final void initialize() {
        try {
            initializeImages();
            initializePanels();
            initializeButtonStyles();
            initializeButtonListener();
            configureResizing();
            addComponentsToPanels();
            revalidate();
            repaint();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Ошибка инициализации " + getClass().getSimpleName() + ": " + ex.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Оставшиеся методы реализуют конкретные классы:
    // void initializeImages();
    // void initializePanels();
    // void initializeButtonStyles();
    // void initializeButtonListener();
    // void configureResizing();
    // void addComponentsToPanels();
}
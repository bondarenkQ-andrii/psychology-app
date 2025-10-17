package com.cydarex.psychologytest.ui;
import com.cydarex.psychologytest.util.ResourceUtil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentEvent;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Менеджер экранов на базе CardLayout. Переведён в инстансный Singleton.
 */
public class CardManager {
    public static final String MAIN_UI = "main_ui";
    public static final String CREATE_TEST_UI = "create_test_ui";

    private static CardManager instance;
    private final JFrame frame;
    private final CardLayout cardLayout;
    private final JPanel cardPanel;
    private final Map<String, JPanel> screens = new LinkedHashMap<>();

    private CardManager() {
        System.setProperty("sun.java2d.uiScale", "1.0");
        frame = new JFrame("Admin Panel \"PsychoQuiz\"");
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

    }

    /**
     * Возвращает Singleton-экземпляр CardManager.
     */
    public static synchronized CardManager getInstance() {
        if (instance == null) {
            instance = new CardManager();
        }
        return instance;
    }

    /**
     * Регистрирует панель в CardLayout.
     */
    public void registerScreen(String name, JPanel screen) {
        screens.put(name, screen);
        cardPanel.add(screen, name);
    }

    /**
     * Инициализация и запуск приложения.
     */
    public void startApp() {
        // Регистрируем экраны
        MainUI mainUI = new MainUI();
        CreateTestUI createUI = new CreateTestUI();
        registerScreen(MAIN_UI, mainUI);
        registerScreen(CREATE_TEST_UI, createUI);

        // Устанавливаем иконку приложения
        ResourceUtil.loadIcon("/PsychoQ_logo.png")
                .ifPresent(icon -> frame.setIconImage(icon.getImage()));

        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(cardPanel);
        frame.setSize(1024, 768);
        frame.setMinimumSize(new Dimension(1024, 768));
        frame.setMaximumSize(new Dimension(1440, 1080));
        frame.setLocationRelativeTo(null);
        // Генерируем событие ресайза для корректного расположения
        frame.dispatchEvent(new ComponentEvent(frame, ComponentEvent.COMPONENT_RESIZED));
        frame.setVisible(true);
    }

    /**
     * Показывает зарегистрированную панель по имени.
     */
    public void showCard(String name) {
        cardLayout.show(cardPanel, name);
    }

    /**
     * Доступ к главному JFrame (для ресайза из UI).
     */
    public JFrame getFrame() {
        return frame;
    }
}
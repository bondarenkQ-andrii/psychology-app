package com.cydarex.psychologytest.ui;


import com.cydarex.psychologytest.util.PanelUtil;
import com.cydarex.psychologytest.util.ResourceUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.Serial;

public class MainUI extends AbstractRenderableUI {
    @Serial
    private static final long serialVersionUID = 1L;

    private final PanelUtil panelUtil = new PanelUtil();
    private ImageIcon mainBg, controlBg, buttonBg, exitBg;
    private JPanel controlPanel, mainPanel, buttonPanel, exitPanel;
    private JButton aboutButton, checkTestButton, createTestButton, exitButton;

    public MainUI() {
        super();
        setLayout(new BorderLayout()); // важен BorderLayout
        initialize();                // panelUtil готов
    }

    @Override
    public void initializeImages() {
        mainBg    = ResourceUtil.loadIcon("/mainBackground.png").orElse(null);
        controlBg = ResourceUtil.loadIcon("/transparentRectangle2.png").orElse(null);
        buttonBg  = ResourceUtil.loadIcon("/transparentRectangle.png").orElse(null);
        exitBg    = ResourceUtil.loadIcon("/buttonRectangle.png").orElse(null);
    }

    @Override
    public void initializePanels() {
        mainPanel    = panelUtil.createImagePanel(mainBg, null);
        controlPanel = panelUtil.createImagePanel(controlBg, new FlowLayout(FlowLayout.LEFT, 30, 0));
        buttonPanel  = panelUtil.createImagePanel(buttonBg, new GridBagLayout());
        exitPanel    = panelUtil.createImagePanel(exitBg, null);
    }

    @Override
    public void initializeButtonStyles() {
        aboutButton = panelUtil.createButton(
                PanelUtil.addSpacing("About", 0),
                new Color(255, 255, 255),
                "/Commissioner-SemiBold.ttf"
        );

        int ICON_TEXT_GAP = 35; // отступ между иконкой и текстом

        // Кнопка «Перевірити тест»
        checkTestButton = panelUtil.createButton(
                "Перевірити тест",
                Color.WHITE,
                Color.BLACK,
                ResourceUtil.loadIcon("/magGlass.png").orElse(null)
        );
        // выравниваем контент (иконка+текст) по центру
        checkTestButton.setHorizontalAlignment(SwingConstants.CENTER);
        // текст по центру кнопки
        // текст справа от иконки
        checkTestButton.setHorizontalTextPosition(SwingConstants.RIGHT);
        checkTestButton.setIconTextGap(ICON_TEXT_GAP);


        // Кнопка «Створити тест»
        createTestButton = panelUtil.createButton(
                "Створити тест",
                Color.BLACK,
                Color.WHITE,
                ResourceUtil.loadIcon("/addPicture.png").orElse(null)
        );
        // выравниваем контент (иконка+текст) по центру
        createTestButton.setHorizontalAlignment(SwingConstants.CENTER);
        // текст по центру кнопки
        // текст справа от иконки
        createTestButton.setHorizontalTextPosition(SwingConstants.RIGHT);
        createTestButton.setIconTextGap(ICON_TEXT_GAP);
        createTestButton.setMargin(new Insets(0,0,0,54));

        // Кнопка выхода
        exitButton = panelUtil.getExitJButton();
    }

    @Override
    public void initializeButtonListener() {
        createTestButton.addActionListener(e ->
                CardManager.getInstance().showCard(CardManager.CREATE_TEST_UI)
        );
        exitButton.addActionListener(e -> System.exit(0));
    }

    @Override
    public void configureResizing() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension size = CardManager.getInstance().getFrame().getContentPane().getSize();
                controlPanel.setBounds(0, 0, size.width, 38);

                int w = Math.min(Math.max(size.width * 2 / 3, 800), 1116);
                int h = Math.min(Math.max(size.height * 2 / 3, 450), 624);
                int x = (size.width - w) / 2;
                int y = (size.height - h) / 2;
                buttonPanel.setBounds(x, y, w, h);

                int bw = (int) (w * 0.85);
                int bh = (int) (h * 0.25);
                checkTestButton.setPreferredSize(new Dimension(bw, bh));
                createTestButton.setPreferredSize(new Dimension(bw, bh));

                aboutButton.setFont(aboutButton.getFont().deriveFont(18f));
                float fs = Math.max((float) h / 10, 24f);
                checkTestButton.setFont(checkTestButton.getFont().deriveFont(fs));
                createTestButton.setFont(createTestButton.getFont().deriveFont(fs));

                int ew = Math.max(size.width / 30, 98);
                int eh = Math.max(size.height / 30, 42);
                Rectangle eb = panelUtil.calculateExitPanelBounds(size, ew, eh);
                exitPanel.setBounds(eb);
                exitButton.setBounds(13, 10, ew, eh);
            }
        });
    }

    @Override
    public void addComponentsToPanels() {
        add(mainPanel, BorderLayout.CENTER);

        // Header
        controlPanel.add(aboutButton);

        // Buttons with fixed width and left alignment
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(50, 10, 50, 10);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        buttonPanel.add(checkTestButton, gbc);

        gbc.gridy = 1;
        buttonPanel.add(createTestButton, gbc);

        // Exit button
        exitPanel.add(exitButton);

        mainPanel.add(controlPanel,BorderLayout.NORTH);
        mainPanel.add(buttonPanel,BorderLayout.CENTER);
        mainPanel.add(exitPanel,BorderLayout.SOUTH);
    }
}

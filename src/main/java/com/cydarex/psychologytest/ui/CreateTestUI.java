package com.cydarex.psychologytest.ui;

import com.cydarex.psychologytest.util.PanelUtil;
import com.cydarex.psychologytest.util.ResourceUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.Serial;

public class CreateTestUI extends AbstractRenderableUI {
    @Serial
    private static final long serialVersionUID = 1L;
    private final String[] positiveEmotions = {
            "Довіра", "Впевненість", "Ейфорія", "Натхненність",
            "Радість", "Доброзичливість", "Інтерес",
            "Моральне піднесення", "Симпатія", "Насолода",
            "Гордість", "Співчуття", "Схвалення"
    };
    private final String[] negativeEmotions = {
            "Довіра", "Впевненість", "Ейфорія", "Натхненність",
            "Радість", "Доброзичливість", "Інтерес",
            "Моральне піднесення", "Симпатія", "Насолода",
            "Гордість", "Співчуття", "Схвалення"
    };

    private final PanelUtil panelUtil = new PanelUtil();

    private ImageIcon mainBg, controlBg,
            exitBg, menuBg,
            menuWhiteBg, creationBg,
            creationWhiteBg, emotionStripe,
            managePanelBg, refreshIcon, stripeIcon, leftArrowIcon, rightArrowIcon;

    private JPanel
            mainPanel, controlPanel,
            exitPanel, menuPanel,
            menuWhitePanel, labelPanel,
            creationPanel, creationWhitePanel,
            optionsPanel, optionsControlPanel, managePanel, buttonWrapper;

    private JButton aboutButton, returnButton, refreshButton, leftButton, rightButton;
    private JLabel labelEmotion, stripeLabel;

    // Для масштабирования шрифтов
    private int baseWhiteWidth = 0;
    private final int baseStrut = 15;

    public CreateTestUI() {
        super();
        initialize();
    }

    @Override
    public void initializeImages() {
          mainBg = ResourceUtil.loadIcon("/mainBackground.png").orElse(null);
        controlBg = ResourceUtil.loadIcon("/transparentRectangle2.png").orElse(null);
        exitBg = ResourceUtil.loadIcon("/buttonRectangle.png").orElse(null);
        menuBg = ResourceUtil.loadIcon("/menuBg.png").orElse(null);
        menuWhiteBg = ResourceUtil.loadIcon("/menuWhitePanel.png").orElse(null);
        creationBg = ResourceUtil.loadIcon("/creationBg.png").orElse(null);
        creationWhiteBg = ResourceUtil.loadIcon("/creationWhiteBg.png").orElse(null);
        emotionStripe = ResourceUtil.loadIcon("/emotionStripe.png").orElse(null);
        managePanelBg = ResourceUtil.loadIcon("/controlPanel.png").orElse(null);
        refreshIcon = ResourceUtil.loadIcon("/refresh_icon.png").orElse(null);
        leftArrowIcon = ResourceUtil.loadIcon("/left-arrow.png").orElse(null);
        rightArrowIcon = ResourceUtil.loadIcon("/right-arrow.png").orElse(null);
    }

    @Override
    public void initializePanels() {
        mainPanel = panelUtil.createImagePanel(mainBg, null);
        controlPanel = panelUtil.createImagePanel(controlBg, new FlowLayout(FlowLayout.LEFT, 30, 0));
        exitPanel = panelUtil.createImagePanel(exitBg, null);
        menuPanel = panelUtil.createImagePanel(menuBg, new GridBagLayout());
        menuWhitePanel = panelUtil.createImagePanel(menuWhiteBg, new BorderLayout());

        labelPanel = new JPanel();
        labelPanel.setOpaque(false);
        labelPanel.setLayout(new BoxLayout(labelPanel, BoxLayout.Y_AXIS));


        optionsControlPanel = new JPanel();
        optionsControlPanel.setOpaque(false);
        optionsControlPanel.setLayout(new BoxLayout(optionsControlPanel, BoxLayout.Y_AXIS));


        managePanel = panelUtil.createImagePanel(managePanelBg, new GridBagLayout());

        // managePanel.setLayout(new BoxLayout(managePanel, BoxLayout.Y_AXIS));
        managePanel.setOpaque(false);

        buttonWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonWrapper.setOpaque(false);


        creationPanel = panelUtil.createImagePanel(creationBg, new GridBagLayout());
        creationWhitePanel = panelUtil.createImagePanel(creationWhiteBg, new BorderLayout());

        add(mainPanel);
    }

    @Override
    public void initializeButtonStyles() {
        aboutButton = panelUtil.createButton("About", new Color(255, 255, 255), "/Commissioner-SemiBold.ttf");
        refreshButton = panelUtil.createIconButtonRounded(refreshIcon, new Color(0x007BFF), 30, 44);
        leftButton = panelUtil.createIconButtonRounded(leftArrowIcon, Color.black, 30, 44);
        rightButton = panelUtil.createIconButtonRounded(rightArrowIcon, Color.black, 30, 44);
        returnButton = panelUtil.getReturnJButton();
    }

    @Override
    public void initializeButtonListener() {
        returnButton.addActionListener(e ->
                CardManager.getInstance().showCard(CardManager.MAIN_UI)
        );
    }

    @Override
    public void configureResizing() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension size = CardManager.getInstance().getFrame().getContentPane().getSize();

                // Масштабування панелей
                mainPanel.setBounds(0, 0, size.width, size.height);
                controlPanel.setBounds(0, 0, size.width, 38);

                int mw = (int) (size.width * 0.48);
                int mh = (int) (size.height * 0.83);
                int centerY = (size.height - mh) / 2;
                menuPanel.setBounds(20, centerY, mw, mh);

                Dimension wsize = new Dimension((int) (size.width * 0.45), (int) (size.height * 0.77));
                menuWhitePanel.setPreferredSize(wsize);
                menuWhitePanel.setSize(wsize);

                int cw = (int) (size.width * 0.45);
                int ch = (int) (size.height * 0.75);
                creationPanel.setBounds(size.width - cw - 20, centerY, cw, ch);

                Dimension cwsize = new Dimension((int) (size.width * 0.42), (int) (size.height * 0.70));
                creationWhitePanel.setPreferredSize(cwsize);
                creationWhitePanel.setSize(cwsize);

                float scaleH = size.width / 1024f;
                float fsH = Math.max(46f * scaleH, 12f);
                if (labelEmotion != null) {
                    labelEmotion.setFont(labelEmotion.getFont().deriveFont(fsH));
                }

                if (stripeLabel != null && emotionStripe != null) {
                    int newW = (int) (size.width * 0.25);
                    int newH = Math.max(4, (int) (size.height * 0.005));
                    Image scaled = emotionStripe.getImage().getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
                    stripeLabel.setIcon(new ImageIcon(scaled));
                    stripeLabel.setPreferredSize(new Dimension(newW, newH));
                    stripeLabel.revalidate();
                }

                int gap = Math.max((int) (baseStrut * scaleH), 8);
                for (Component c : labelPanel.getComponents()) {
                    if (c instanceof Box.Filler) {
                        Dimension d = new Dimension(0, gap);
                        c.setPreferredSize(d);
                        c.setMinimumSize(d);
                        c.setMaximumSize(d);
                    }
                }
                labelPanel.revalidate();

                if (baseWhiteWidth == 0) {
                    baseWhiteWidth = menuWhitePanel.getWidth();
                }
                float wpScale = menuWhitePanel.getWidth() / (float) baseWhiteWidth;

                for (Component comp : optionsPanel.getComponents()) {
                    if (comp instanceof JPanel pairPanel) {
                        JLabel lbl = (JLabel) pairPanel.getClientProperty("label");
                        JCheckBox cb = (JCheckBox) pairPanel.getClientProperty("checkbox");
                        JLabel stripe = (JLabel) pairPanel.getClientProperty("stripeLabel");

                        Font rawFont = (Font) lbl.getClientProperty("baseFontRaw");
                        Float baseSize = (Float) lbl.getClientProperty("baseFontSize");

                        if (rawFont != null && baseSize != null) {
                            // ширина menuWhitePanel используется как базовый масштаб
                            float scale = menuWhitePanel.getWidth() / 850f; // ← можно подбирать
                            float newSz = Math.min(Math.max(baseSize * scale, 17f), 30f); // ↓ ↑ границы
                            lbl.setFont(rawFont.deriveFont(newSz));
                        }

                        if (cb != null) {
                            Font bf = (Font) cb.getClientProperty("baseCheckboxFont");
                            if (bf != null) {
                                float newSz = Math.max(bf.getSize2D() * wpScale, 10f);
                                cb.setFont(bf.deriveFont(newSz));
                            }
                            Insets in = (Insets) cb.getClientProperty("baseMargin");
                            if (in != null) {
                                int m = (int) (in.top * wpScale);
                                cb.setMargin(new Insets(m, m, m, m));
                            }
                        }
                        int iconSize = Math.max((int) (16 * wpScale), 12); // базовый размер 16px



                        Image imgOff = (Image) cb.getClientProperty("icon_off");
                        Image imgOn = (Image) cb.getClientProperty("icon_on");
                        Image imgHover = (Image) cb.getClientProperty("icon_hover");
                        Image imgPress = (Image) cb.getClientProperty("icon_press");
                        cb.setIcon(new ImageIcon(imgOff.getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH)));
                        cb.setSelectedIcon(new ImageIcon(imgOn.getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH)));
                        cb.setRolloverIcon(new ImageIcon(imgHover.getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH)));
                        cb.setPressedIcon(new ImageIcon(imgPress.getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH)));


                        if (stripe != null && cb.isSelected()) {
//                            ImageIcon stripeIcon = ResourceUtil.loadIcon("/emotionStripe.png").orElse(null);
                            if (stripeIcon != null) {
                                SwingUtilities.invokeLater(() -> {
                                    int w = lbl.getWidth();
                                    Image image = stripeIcon.getImage().getScaledInstance(w, 4, Image.SCALE_SMOOTH);
                                    stripe.setIcon(new ImageIcon(image));
                                    stripe.setPreferredSize(new Dimension(w, 4));
                                    stripe.revalidate();
                                    stripe.repaint();
                                });
                            }
                        }
                    }
                }

                optionsPanel.revalidate();
                optionsPanel.repaint();

                int mpWidth = (int) Math.max(size.width / 2.4, 12);
                int mpHeight = Math.max(size.height / 11, 40);
                Dimension mpSize = new Dimension(mpWidth, mpHeight);

                managePanel.setPreferredSize(mpSize);
                managePanel.setMaximumSize(mpSize);
                managePanel.setMinimumSize(mpSize);
                managePanel.setSize(mpSize);

                int rw = Math.max(size.width / 30, 98);
                int rh = Math.max(size.height / 30, 42);
                Rectangle rbb = panelUtil.calculateExitPanelBounds(size, rw, rh);
                exitPanel.setBounds(rbb);
                returnButton.setBounds(13, 10, rw, rh);
                aboutButton.setFont(aboutButton.getFont().deriveFont(18f));

                boolean disableButtonVerticalScaling = size.height >= 768 && size.width <= 1280;

                int buttonHeight = disableButtonVerticalScaling ? 42 : Math.max(size.height / 18, 42);
                int buttonWidth = Math.max((int) (buttonHeight * 2.8), 100); // або 100 фіксовано

// REFRESH
                refreshButton.setPreferredSize(new Dimension(buttonWidth, buttonHeight));
                refreshButton.setMaximumSize(new Dimension(buttonWidth, buttonHeight));
                refreshButton.setMinimumSize(new Dimension(buttonWidth, buttonHeight));
                refreshButton.revalidate();

// LEFT
                leftButton.setPreferredSize(new Dimension(buttonWidth, buttonHeight));
                leftButton.setMaximumSize(new Dimension(buttonWidth, buttonHeight));
                leftButton.setMinimumSize(new Dimension(buttonWidth, buttonHeight));
                leftButton.revalidate();
// RIGHT
                rightButton.setPreferredSize(new Dimension(buttonWidth, buttonHeight));
                rightButton.setMaximumSize(new Dimension(buttonWidth, buttonHeight));
                rightButton.setMinimumSize(new Dimension(buttonWidth, buttonHeight));
                rightButton.revalidate();

// REFRESH ICON
                if (refreshIcon != null) {
                    Image rawImg = refreshIcon.getImage();
                    int rawW = refreshIcon.getIconWidth();
                    int rawH = refreshIcon.getIconHeight();
                    int targetH = (int) (buttonHeight * 0.85);
                    int targetW = (int) ((rawW / (float) rawH) * targetH);
                    Image scaled = rawImg.getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
                    refreshButton.setIcon(new ImageIcon(scaled));
                }
            }

        });
    }

    @Override
    public void addComponentsToPanels() {
        // Header
        controlPanel.add(aboutButton);
        mainPanel.add(controlPanel);

        // Title + stripe
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;
        menuPanel.add(menuWhitePanel, gbc);

        // Собираем labelPanel
        labelPanel.add(Box.createVerticalStrut(20));
        labelPanel.add(getEmotionLabel());
        labelPanel.add(Box.createVerticalStrut(20));
        if (emotionStripe != null) {
            stripeLabel = new JLabel();
            stripeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            labelPanel.add(stripeLabel);
        }
        labelPanel.add(Box.createVerticalStrut(20));

        // Создаём optionsPanel
        optionsPanel = createDynamicCheckboxGrid(positiveEmotions);

        // заполнитель сверху
        buttonWrapper = new JPanel();
        buttonWrapper.setLayout(new BoxLayout(buttonWrapper, BoxLayout.X_AXIS));
        buttonWrapper.setOpaque(false);

        buttonWrapper.removeAll();

        buttonWrapper.add(refreshButton);


        buttonWrapper.add(Box.createHorizontalGlue());  // толкает дальше вправо
        buttonWrapper.add(leftButton);
        buttonWrapper.add(Box.createHorizontalStrut(12));
        buttonWrapper.add(rightButton);

        buttonWrapper.revalidate();
        buttonWrapper.repaint();

        GridBagConstraints mpConstraints = new GridBagConstraints();
        mpConstraints.gridx = 0;
        mpConstraints.gridy = 0;
        mpConstraints.weightx = 1.0;
        mpConstraints.weighty = 1.0;
        mpConstraints.fill = GridBagConstraints.HORIZONTAL;
        mpConstraints.anchor = GridBagConstraints.WEST;  // ← строго по левому краю
        mpConstraints.insets = new Insets(0, 20, 7, 20);

          managePanel.add(buttonWrapper, mpConstraints);



        optionsControlPanel.add(managePanel);

        optionsControlPanel.add(Box.createVerticalStrut(30));

        // Добавляем в menuWhitePanel так, чтобы optionsPanel растягивался
        menuWhitePanel.add(labelPanel, BorderLayout.NORTH);
        menuWhitePanel.add(optionsPanel, BorderLayout.CENTER);
        menuWhitePanel.add(optionsControlPanel, BorderLayout.SOUTH);

        mainPanel.add(menuPanel);

        // Creation panel
        creationPanel.add(creationWhitePanel, gbc);
        mainPanel.add(creationPanel);

        // Footer
        exitPanel.add(returnButton);
        mainPanel.add(exitPanel);
    }

    private JLabel getEmotionLabel() {
        labelEmotion = new JLabel("Позитивні емоції");
        ResourceUtil.loadFont("/CommissionerThin.ttf", 0)
                .ifPresent(labelEmotion::setFont);
        labelEmotion.setAlignmentX(Component.CENTER_ALIGNMENT);
        return labelEmotion;
    }

    private JPanel createDynamicCheckboxGrid(String[] labels) {

        int cols = 2;
        int rows = (labels.length + cols - 1) / cols;

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(10, 15, 5, 15));

        stripeIcon = ResourceUtil.loadIcon("/emotionStripe.png").orElse(null);

        for (int i = 0; i < labels.length; i++) {
            int col = i / rows;
            int row = i % rows;

            JLabel lbl = new JLabel(labels[i], SwingConstants.RIGHT);
            ResourceUtil.loadFont("/Inter_18pt-Regular.ttf", 1f)
                    .ifPresent(f -> {
                        float baseSize = 24f; // разумный начальный размер
                        lbl.setFont(f.deriveFont(baseSize));
                        lbl.putClientProperty("baseFontRaw", f);        // сохраняем сырой шрифт
                        lbl.putClientProperty("baseFontSize", baseSize);
                    });

            lbl.setVerticalAlignment(SwingConstants.CENTER); // выравнивание по центру
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 2, 0)); // легкий отступ снизу
            lbl.setHorizontalAlignment(SwingConstants.RIGHT);

            JLabel stripeLabel = new JLabel();
            stripeLabel.setPreferredSize(new Dimension(0, 2));
            stripeLabel.setMinimumSize(new Dimension(0, 2));
            stripeLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
            stripeLabel.setOpaque(false);         // по умолчанию — невидимый фон
            stripeLabel.setIcon(null);            // нет иконки сначала
            stripeLabel.setVisible(true);         // ВСЕГДА видим (Swing резервирует место)

            JPanel labelContainer = new JPanel();
            labelContainer.setLayout(new BoxLayout(labelContainer, BoxLayout.Y_AXIS));
            labelContainer.setOpaque(false);

            lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
            stripeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            labelContainer.add(lbl);
            labelContainer.add(stripeLabel);

            JCheckBox cb = new JCheckBox();
            cb.setOpaque(false);


            cb.putClientProperty("baseMargin", cb.getMargin());

            ImageIcon offIcon = ResourceUtil.loadIcon("/checkbox_off.png").orElse(null);
            ImageIcon onIcon = ResourceUtil.loadIcon("/checkbox_on.png").orElse(null);
            ImageIcon hoverIcon = ResourceUtil.loadIcon("/checkbox_hover.png").orElse(offIcon);
            ImageIcon pressIcon = ResourceUtil.loadIcon("/checkbox_pressed.png").orElse(onIcon);

            // Сохраняем исходные образы
            if (offIcon != null) cb.putClientProperty("icon_off", offIcon.getImage());
            if (onIcon != null) cb.putClientProperty("icon_on", onIcon.getImage());
            if (hoverIcon != null) cb.putClientProperty("icon_hover", hoverIcon.getImage());
            if (pressIcon != null) cb.putClientProperty("icon_press", pressIcon.getImage());

            cb.setIcon(offIcon);
            cb.setSelectedIcon(onIcon);
            cb.setRolloverIcon(hoverIcon);
            cb.setPressedIcon(pressIcon);

            cb.addItemListener(e -> {
                boolean selected = cb.isSelected();
                if (selected && stripeIcon != null) {
                    int w = lbl.getWidth();
                    Image scaled = stripeIcon.getImage().getScaledInstance(w, 4, Image.SCALE_SMOOTH);
                    stripeLabel.setIcon(new ImageIcon(scaled));
                    stripeLabel.setBackground(new Color(0, 0, 0, 0)); // прозрачный фон
                    stripeLabel.repaint();
                } else {
                    stripeLabel.setIcon(null);
                    stripeLabel.setOpaque(false);
                    stripeLabel.repaint();
                }
            });

//            cb.addMouseListener(new MouseAdapter() {
//                @Override
//                public void mouseEntered(MouseEvent e) {
//                    if (!cb.isSelected()) cb.setIcon(hoverIcon);
//                }
//
//                @Override
//                public void mouseExited(MouseEvent e) {
//                    cb.setIcon(cb.isSelected() ? onIcon : offIcon);
//                }
//
//                @Override
//                public void mousePressed(MouseEvent e) {
//                    // Сбросить selectedIcon временно, чтобы он не мешал ручному setIcon
//                    Icon selectedIcon = cb.getSelectedIcon();
//                    cb.setSelectedIcon(null);
//                    cb.setIcon(pressIcon);
//                    cb.putClientProperty("wasSelectedIcon", selectedIcon); // сохранить
//                }
//
//                @Override
//                public void mouseReleased(MouseEvent e) {
//                    Icon selectedIcon = (Icon) cb.getClientProperty("wasSelectedIcon");
//                    if (selectedIcon != null) cb.setSelectedIcon(selectedIcon);
//                    cb.setIcon(cb.isSelected() ? onIcon : hoverIcon);
//                }
//            });


            JPanel pair = new JPanel(new BorderLayout(15, 0));

            pair.setOpaque(false);
            pair.add(labelContainer, BorderLayout.WEST);
            pair.add(cb, BorderLayout.EAST);

            pair.putClientProperty("label", lbl);
            pair.putClientProperty("checkbox", cb);
            pair.putClientProperty("stripeLabel", stripeLabel);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = col;
            gbc.gridy = row;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            gbc.weighty = 1.0;
            gbc.insets = new Insets(0, 5 + (col == 1 ? 10 : 0), 8, 5);

            grid.add(pair, gbc);
        }

        GridBagConstraints fillerGbc = new GridBagConstraints();
        fillerGbc.gridx = 0;
        fillerGbc.gridy = 1000;
        fillerGbc.weighty = 1.0;
        fillerGbc.fill = GridBagConstraints.VERTICAL;
        grid.add(Box.createVerticalGlue(), fillerGbc);

        return grid;
    }


}
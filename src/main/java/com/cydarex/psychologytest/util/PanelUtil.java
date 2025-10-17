package com.cydarex.psychologytest.util;

import com.cydarex.psychologytest.ui.CreateTestUI;
import com.cydarex.psychologytest.ui.MainUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;

public final class PanelUtil {

    /**
     * Создаёт JPanel с фоновым изображением и заданным LayoutManager.
     */
    public JPanel createImagePanel(ImageIcon image, LayoutManager layout) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (image != null) {
                    g.drawImage(image.getImage(), 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        panel.setLayout(layout);
        panel.setOpaque(false);
        return panel;
    }

    /**
     * Добавляет между символами text пробелы в процентах от длины строки.
     */
    public static String addSpacing(String text, double percentage) {
        if (text == null || text.isEmpty() || percentage < 0) {
            return text;
        }
        int spaceCount = (int) Math.round(text.length() * (percentage / 100.0));
        String spacing = " ".repeat(spaceCount);
        return String.join(spacing, text.split(""));
    }

    /**
     * Рассчитывает bounds для панели выхода (с учётом отступов).
     */
    public Rectangle calculateExitPanelBounds(Dimension parentSize, int buttonWidth, int buttonHeight) {
        int panelWidth = buttonWidth + 25;
        int panelHeight = buttonHeight + 25;
        int x = parentSize.width - panelWidth - 35;
        int y = parentSize.height - panelHeight - 35;
        return new Rectangle(x, y, panelWidth, panelHeight);
    }

    /**
     * Создаёт текстовую кнопку с кастомным шрифтом и эффектами hover/press.
     */
    public JButton createButton(String text, Color color, String fontName) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // Меняем цвет текста в зависимости от состояния
                if (getModel().isPressed()) {
                    setForeground(Color.DARK_GRAY);
                } else if (getModel().isRollover()) {
                    setForeground(Color.GRAY);
                } else {
                    setForeground(color);
                }

                // Если хочешь рисовать свой фон — делай это здесь ДО super(...)
                // g2.setColor(new Color(255,255,255,200));
                // g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                super.paintComponent(g2);
                g2.dispose();
            }
        };

        // Центровка текста
        button.setHorizontalAlignment(SwingConstants.CENTER);

        // Прозрачности/рамки по желанию
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(false);

        // Шрифт
        try (InputStream in = MainUI.class.getResourceAsStream(fontName)) {
            if (in != null) {
                Font base = Font.createFont(Font.TRUETYPE_FONT, in);
                button.setFont(base.deriveFont(Font.PLAIN, 16f)); // не забудь указать размер!
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return button;
    }

    /**
     * Создаёт кнопку с иконкой на фоне закруглённого прямоугольника.
     */
    public JButton createButton(String text, Color fgColor, Color bgColor, ImageIcon image) {
        JButton button = new JButton(text, image) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON
                );
                if (getModel().isPressed()) {
                    g2.setColor(Color.DARK_GRAY);
                } else if (getModel().isRollover()) {
                    g2.setColor(Color.GRAY);
                } else {
                    g2.setColor(bgColor);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                // --- Обводка (рамка) ---
                g2.setStroke(new BasicStroke(0.3f)); // толщина линии
                g2.setColor(new Color(0, 0, 0)); // цвет рамки (можно fgColor)
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);
                super.paintComponent(g);
            }
        };

        try (InputStream fontStream = MainUI.class.getResourceAsStream("/CommissionerThin.ttf")) {
            button.setForeground(fgColor);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            button.setContentAreaFilled(false);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(false);
            if (fontStream != null) {
                Font customFont = Font.createFont(Font.TRUETYPE_FONT, fontStream);
                button.setFont(customFont);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return button;
    }

    /**
     * Кнопка выхода из userInterface.MainUI — иконка двери (exitIcon.png).
     */
    public JButton getExitJButton() {
        JButton exitButton = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON
                );
                if (getModel().isPressed()) {
                    g2.setColor(new Color(200, 50, 50));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 80, 80));
                } else {
                    g2.setColor(new Color(255, 99, 99));
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                ImageIcon icon = new ImageIcon(MainUI.class.getResource("/exitIcon.png"));
                int iconX = (getWidth() - icon.getIconWidth()) / 2;
                int iconY = (getHeight() - icon.getIconHeight()) / 2;
                g2.drawImage(icon.getImage(), iconX, iconY, this);
            }

            @Override
            protected void paintBorder(Graphics g) {
            }

            @Override
            public boolean isFocusTraversable() {
                return false;
            }
        };
        exitButton.setPreferredSize(new Dimension(100, 50));
        exitButton.setContentAreaFilled(false);
        exitButton.setFocusPainted(false);
        exitButton.setBorderPainted(false);
        exitButton.setOpaque(false);
        return exitButton;
    }

    /**
     * Кнопка возврата из userInterface.CreateTestUI — крестик (X.png).
     */
    public JButton getReturnJButton() {
        JButton returnButton = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON
                );
                if (getModel().isPressed()) {
                    g2.setColor(new Color(200, 50, 50));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 80, 80));
                } else {
                    g2.setColor(new Color(255, 99, 99));
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                ImageIcon icon = new ImageIcon(CreateTestUI.class.getResource("/X.png"));
                int iconX = (getWidth() - icon.getIconWidth()) / 2;
                int iconY = (getHeight() - icon.getIconHeight()) / 2;
                g2.drawImage(icon.getImage(), iconX, iconY, this);
            }

            @Override
            protected void paintBorder(Graphics g) {
            }

            @Override
            public boolean isFocusTraversable() {
                return false;
            }
        };
        returnButton.setPreferredSize(new Dimension(100, 50));
        returnButton.setContentAreaFilled(false);
        returnButton.setFocusPainted(false);
        returnButton.setBorderPainted(false);
        returnButton.setOpaque(false);
        return returnButton;
    }

    public JButton createIconButtonRounded(ImageIcon icon, Color background, int arc, int size) {
        JButton button = new JButton(icon) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


                if (background == Color.black) {
                    if (getModel().isPressed()) {
                        g2.setColor(Color.DARK_GRAY);
                    } else if (getModel().isRollover()) {
                        g2.setColor(Color.GRAY);
                    } else {
                        g2.setColor(background);
                    }
                } else {
                    if (getModel().isPressed()) {
                        g2.setColor(background.darker());
                    } else if (getModel().isRollover()) {
                        g2.setColor(background.brighter());
                    } else {
                        g2.setColor(background);
                    }
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
            }

            @Override
            public boolean isFocusTraversable() {
                return false;
            }
        };

        button.setPreferredSize(new Dimension(size, size));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setFocusable(false);

        return button;
    }

    public void updateCheckboxIcon(JCheckBox cb) {
        boolean selected = cb.isSelected();
        Image imgOff = (Image) cb.getClientProperty("icon_off");
        Image imgOn = (Image) cb.getClientProperty("icon_on");
        if (imgOff != null && imgOn != null) {
            cb.setIcon(new ImageIcon((selected ? imgOn : imgOff)
                    .getScaledInstance(cb.getIcon().getIconWidth(), cb.getIcon().getIconHeight(), Image.SCALE_SMOOTH)));
        }
    }
}

package com.cydarex.psychologytest.util;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

/**
 * Утилитный класс для безопасной загрузки ресурсов (иконок и шрифтов) без использования URL.
 */
public final class ResourceUtil {
    private ResourceUtil() {
    }

    /**
     * Загружает ImageIcon из ресурсов classpath через InputStream и ImageIO.
     * Возвращает Optional.empty(), если ресурс не найден или произошла ошибка чтения.
     */
    public static Optional<ImageIcon> loadIcon(String resourcePath) {
        try (InputStream is = ResourceUtil.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                System.err.println("Icon not found: " + resourcePath);
                return Optional.empty();
            }
            BufferedImage img = ImageIO.read(is);
            return Optional.of(new ImageIcon(img));
        } catch (IOException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public static BufferedImage loadIconAsBufferedImage(String path, int width, int height) {
        try {
            ImageIcon icon = loadIcon(path).orElse(null);
            if (icon == null) return null;

            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = image.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.drawImage(icon.getImage(), 0, 0, width, height, null);
            g2.dispose();
            return image;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Загружает TrueType-шрифт из ресурсов classpath через InputStream.
     * Возвращает Optional.empty(), если ресурс не найден или некорректен.
     *
     * @param resourcePath путь к файлу шрифта внутри jar
     * @param size         размер шрифта
     */
    public static Optional<Font> loadFont(String resourcePath, float size) {
        try (InputStream is = ResourceUtil.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                System.err.println("Font not found: " + resourcePath);
                return Optional.empty();
            }
            Font font = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(size);
            return Optional.of(font);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public class OffsetImageIcon extends ImageIcon {
        private final int offsetX;

        public OffsetImageIcon(ImageIcon delegate, int offsetX) {
            super(delegate.getImage());
            this.offsetX = offsetX;
            // чтобы описание и другие свойства сохранились
            setDescription(delegate.getDescription());
        }

        @Override
        public int getIconWidth() {
            // расширяем ширину на offsetX
            return super.getIconWidth() + offsetX;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            // рисуем картинку сдвинутой вправо
            super.paintIcon(c, g, x + offsetX, y);
        }
    }

}

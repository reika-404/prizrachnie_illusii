import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class FontExample {
    public static Font loadCustomFont(String path, float size) {

            try (InputStream is = FontExample.class.getResourceAsStream(path)) {

                if (is == null) {
                    throw new IOException("Файл шрифта не найден в ресурсах: " + path);
                }

                Font baseFont = Font.createFont(Font.TRUETYPE_FONT, is);

                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                ge.registerFont(baseFont);

            return baseFont.deriveFont(size);//размер файла

        } catch (IOException | FontFormatException e) {
            return new Font("Arial", Font.PLAIN, (int) size);//на всякий случай
        }
    }
}
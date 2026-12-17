import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public abstract class LocationBase extends JPanel {
    protected static final int SPEED = 5;
    protected static final Color dark_brown = new Color(112, 63, 55);
   protected static final Color cream = new Color(246, 228, 189);
    protected static final BufferedImage tochka, hina_mae1, hina_ushi1, hina_migi1, hina_hida1,
            hina_mae_venok,hina_ushi_venok, hina_migi_venok,hina_hida_venok,
            nekto_mae,nekto_ushi, nekto_migi, nekto_hida,
            aki_mae,aki_ushi,aki_migi,aki_hida,
            raku_mae,raku_ushi,raku_migi,raku_hida,
            yue_mae,yue_ushi,yue_migi,yue_hida,
            aoba_mae,aoba_ushi,aoba_migi,aoba_hida,
            ryu_mae,ryu_ushi,ryu_migi,ryu_hida;

    static {
        try {
            tochka = ImageIO.read(new File("src\\inhren\\black_star.png"));
            hina_mae1 = ImageIO.read(new File("src\\inhren\\hina_mae.png"));
            hina_ushi1 = ImageIO.read(new File("src\\inhren\\hina_2ushi.png"));
            hina_migi1 = ImageIO.read(new File("src\\inhren\\hina_migi.png"));
            hina_hida1 = ImageIO.read(new File("src\\inhren\\hina_hida.png"));
            hina_mae_venok = ImageIO.read(new File("src\\inhren\\hina_mae_venok.png"));
            hina_ushi_venok = ImageIO.read(new File("src\\inhren\\hina_ushi_venok.png"));
            hina_migi_venok = ImageIO.read(new File("src\\inhren\\hina_migi_venok.png"));
            hina_hida_venok = ImageIO.read(new File("src\\inhren\\hina_hida_venok.png"));
            nekto_mae = ImageIO.read(new File("src\\inhren\\nekto_2mae.png"));
            nekto_ushi = ImageIO.read(new File("src\\inhren\\nekto_ushi.png"));
            nekto_migi = ImageIO.read(new File("src\\inhren\\nekto_migi.png"));
            nekto_hida = ImageIO.read(new File("src\\inhren\\nekto_hida.png"));
            aki_mae = ImageIO.read(new File("src\\inhren\\aki_mae.png"));
            aki_ushi = ImageIO.read(new File("src\\inhren\\aki_ushi.png"));
            aki_migi = ImageIO.read(new File("src\\inhren\\aki_migi.png"));
            aki_hida = ImageIO.read(new File("src\\inhren\\aki_hida.png"));
            raku_mae = ImageIO.read(new File("src\\inhren\\raku_mae.png"));
            raku_ushi = ImageIO.read(new File("src\\inhren\\raku_ushi.png"));
            raku_migi = ImageIO.read(new File("src\\inhren\\raku_migi.png"));
            raku_hida = ImageIO.read(new File("src\\inhren\\raku_hida.png"));
            yue_mae = ImageIO.read(new File("src\\inhren\\yue_mae.png"));
            yue_ushi = ImageIO.read(new File("src\\inhren\\yue_ushi.png"));
            yue_migi = ImageIO.read(new File("src\\inhren\\yue_migi.png"));
            yue_hida = ImageIO.read(new File("src\\inhren\\yue_hida.png"));
            aoba_mae = ImageIO.read(new File("src\\inhren\\aoba_mae.png"));
            aoba_ushi = ImageIO.read(new File("src\\inhren\\aoba_ushi.png"));
            aoba_migi = ImageIO.read(new File("src\\inhren\\aoba_migi.png"));
            aoba_hida = ImageIO.read(new File("src\\inhren\\aoba_hida.png"));
            ryu_mae = ImageIO.read(new File("src\\inhren\\ryu_mae.png"));
            ryu_ushi = ImageIO.read(new File("src\\inhren\\ryu_ushi.png"));
            ryu_migi = ImageIO.read(new File("src\\inhren\\ryu_migi.png"));
            ryu_hida = ImageIO.read(new File("src\\inhren\\ryu_hida.png"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    protected LocationBase() {
        setFocusable(true);
    }

    //имя локации для CardLayout
    public abstract String getLocationId();
};


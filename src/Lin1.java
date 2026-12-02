import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Lin1 {
    private BufferedImage lin_ushi, lin_mae, lin_migi, lin_hida;
    private int x,y;
    public final int lin_width = 58;
    public final int lin_height = 118;
    public final int lin_bok_width = 32;


    Lin1(int x_, int y_)
    {
        try {
            lin_ushi = ImageIO.read(new File("src\\inhren\\lin_ushi.png"));
            lin_mae = ImageIO.read(new File("src\\inhren\\lin_2mae.png"));
            lin_migi = ImageIO.read(new File("src\\inhren\\lin_2migi.png"));
            lin_hida = ImageIO.read(new File("src\\inhren\\lin_2hida.png"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        x = x_;
        y = y_;
    }

    void move(int delta_x, int delta_y)
    {
        y+=delta_y;
        x+=delta_x;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x_) {
        x = x_;
    }

    public void setY(int y_) {
        y = y_;
    }

    public BufferedImage getLin_ushi() {
        return lin_ushi;
    }
    public BufferedImage getLin_mae() {
        return lin_mae;
    }
    public BufferedImage getLin_migi() {
        return lin_migi;
    }
    public BufferedImage getLin_hida() {
        return lin_hida;
    }
}

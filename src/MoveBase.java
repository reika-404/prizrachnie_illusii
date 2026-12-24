import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class MoveBase {
    private BufferedImage image, mae, ushi, hida, migi;
    private int x,y;
    private int dx=0;//dx это ширина боковой картинки минус ширина прямой картинки объекта
    private double footRatio=1;

    MoveBase(int x_, int y_)//простая хренька
    {
        x = x_;
        y = y_;
    }
    MoveBase(int x_, int y_, BufferedImage image) // для листа
    {

        x = x_;
        y = y_;
        this.image = image;
    }
    // Новый конструктор с настройкой высоты основания
    public MoveBase(int x_, int y_, BufferedImage image, double footRatio) {  // если перснонажик могет ходит сзади там...
        x = x_;
        y = y_;
        this.image = image;
        this.footRatio = footRatio;
    }
    public MoveBase(int x_, int y_, BufferedImage image, double footRatio,BufferedImage mae, BufferedImage ushi,BufferedImage migi, BufferedImage hida) {  // если перснонажик  вертится
        x = x_;
        y = y_;
        this.image = image;
        this.mae=mae;
        this.ushi=ushi;
        this.migi=migi;
        this.hida=hida;
        dx=mae.getHeight()-migi.getHeight();

        this.footRatio = footRatio;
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

    public BufferedImage getImg(){return image; }
    public BufferedImage getImgMae(){return mae; }
    public BufferedImage getImgUshi(){return ushi; }
    public BufferedImage getImgMigi(){return migi; }
    public BufferedImage getImgHida(){return hida; }
    public int getDx(){return dx; }

    public void setImg(BufferedImage image) { this.image = image; }
    public void turnMae() { this.image = mae; }
    public void turnUshi() { this.image = ushi; }
    public void turnMigi() { this.image = migi; }
    public void turnHida() { this.image = migi; }

    //без извращений токо для неигровых объектов и то, если известно, что тот не врежется
    public void turn( BufferedImage newImg) {
        boolean wasSide = (getImg() == getImgMigi() || getImg() == getImgHida());//боковой  щас
        boolean isSide = (newImg ==getImgMigi() || newImg == getImgHida());// будет

        // смещение при смене прямого и бокового из-за разницы в ширине
        if (isSide && !wasSide) {
            setX(getX() + dx);
        } else if (!isSide && wasSide) {
            setX(getX() - dx);
        }

        setImg(newImg);
    }

    public double getFootRatio() { return footRatio; }
    public void setFootRatio(double footRatio) { this.footRatio = footRatio; }

    public void draw(Graphics g) {
        if (image != null) {
            g.drawImage(image, x, y, null);
        }
    }

}

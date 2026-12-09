import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class MoveBase {
    private BufferedImage image;
    private int x,y;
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
        this.x = x_;
        this.y = y_;
        this.image = image;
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

    public BufferedImage getImg(){

        return image; }
    public void setImg(BufferedImage image) { this.image = image; }

    public double getFootRatio() { return footRatio; }
    public void setFootRatio(double footRatio) { this.footRatio = footRatio; }

}

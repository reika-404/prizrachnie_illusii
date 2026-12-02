import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class MoveBase {

    private int x,y;

    MoveBase(int x_, int y_)
    {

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



}

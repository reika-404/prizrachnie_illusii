import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.List;

public class Norm_locate {

    public static boolean locate(BufferedImage img1, int x1, int y1, double ratio1,
                                 BufferedImage img2, int x2, int y2, double ratio2) {
        if (img1 == null || img2 == null) return false;//если картинок нету, то и столкновения очев тоже

        int h1 = img1.getHeight();
        int footHeight1 = Math.max(1, (int) (h1 * ratio1));//высота ног+ она хотя бы 1
        int footTop1 = y1 + (h1 - footHeight1);// верхушка ног

        int h2 = img2.getHeight();
        int footHeight2 = Math.max(1, (int) (h2 * ratio2));
        int footTop2 = y2 + (h2 - footHeight2);

        //прямоугольники ног
        Rectangle rect1 = new Rectangle(x1, footTop1, img1.getWidth(), footHeight1);
        Rectangle rect2 = new Rectangle(x2, footTop2, img2.getWidth(), footHeight2);

        if (!rect1.intersects(rect2)) {//если не пересекаются прямоугольники, то пересечения картинок очев нет
            return false;
        }

        Rectangle intersection = rect1.intersection(rect2);// общий прямоугольник

        for (int x = intersection.x; x < intersection.x + intersection.width; x++) {
            for (int y = intersection.y; y < intersection.y + intersection.height; y++) {
                //получения цвета пересекающихся пикселей
                int pixel1 = img1.getRGB(x - x1, y - y1);
                int pixel2 = img2.getRGB(x - x2, y - y2);

                //получение прозрачности
                int alpha1 = (pixel1 >> 24) & 0xff;// побитовый сдвиг вправо и сравнивает это число с ff(1 токо там где 1 в обоих местах)
                int alpha2 = (pixel2 >> 24) & 0xff;

                if (alpha1 > 10 && alpha2 > 10) {//если почти не прозрачные, то сталкиваются
                    return true;
                }
            }
        }
        return false;// по умолчанию столкновения нема
    }

    //в общем виде с листом
    public static boolean checkAnyCollision(BufferedImage charImg, int charX, int charY, double charRatio,
                                            List<MoveBase> obstacles) {
        for (MoveBase obs : obstacles) {
            if (locate(charImg, charX, charY, charRatio, obs.getImg(), obs.getX(), obs.getY(), obs.getFootRatio())) {
                return true;
            }
        }
        return false;
    }

    //общий вид с листом для хрени с отходом
    public static Point resolveAllCollisions(BufferedImage charImg, int charX, int charY, double charRatio,
                                             List<MoveBase> obstacles, int preferX, int preferY) {
        Point currentPos = new Point(charX, charY);

        for (MoveBase obs : obstacles) {
            currentPos = resolveCollision(
                    charImg, currentPos.x, currentPos.y, charRatio,
                    obs.getImg(), obs.getX(), obs.getY(), obs.getFootRatio(),
                    preferX, preferY
            );
        }
        return currentPos;
    }
    //без желаемого результата
    public static Point resolveAllCollisions(BufferedImage charImg, int charX, int charY, double charRatio,
                                             List<MoveBase> obstacles) {
        return resolveAllCollisions(charImg, charX, charY, charRatio, obstacles, 0, 0);
    }

    //хренька с отходом
    public static Point resolveCollision(BufferedImage charImg, int charX, int charY, double charRatio,
                                         BufferedImage obsImg, int obsX, int obsY, double obsRatio,int preferX, int preferY) {
        if (!locate(charImg, charX, charY, charRatio, obsImg, obsX, obsY, obsRatio)) {
            return new Point(charX, charY);
        }

        int footH1 = (int) (charImg.getHeight() * charRatio);//высота ног
        int h1 = charImg.getHeight();
        Rectangle rect1 = new Rectangle(charX, charY + h1 - footH1, charImg.getWidth(), footH1);//пямоугольник ног


        int footH2 = (int) (obsImg.getHeight() * obsRatio);
        int h2 = obsImg.getHeight();
        Rectangle rect2 = new Rectangle(obsX, obsY + h2 - footH2, obsImg.getWidth(), footH2);

        Rectangle inter = rect1.intersection(rect2);//их пересечение

        //изначальное смещение
        int stepX = 0;
        int stepY = 0;

        //куда переть?
        if (preferX != 0 && inter.width <= charImg.getWidth() / 2) {//при повороте направо/налево пытается сдвинутся по диагонали если не оч далеко
            stepX = (rect1.getCenterX() > inter.getCenterX()) ? 1 : -1;//если перс правее, то 1, если левее, то -1
        } else if (preferY != 0 && inter.height <= footH1) {//аналогично по вертикали
            stepY = (rect1.getCenterY() > inter.getCenterY()) ? 1 : -1;
        }
        //если как хочется далеко или если не хочется, тогда где ближе
        else if (inter.width < inter.height) {
            stepX = (rect1.getCenterX() > inter.getCenterX()) ? 1 : -1;
        } else {
            stepY = (rect1.getCenterY() > inter.getCenterY()) ? 1 : -1;
        }

        int maxPush = Math.max(charImg.getWidth(), charImg.getHeight());//максимальный сдвиг на всякий случай.... чтобы все пе полетело
        int steps = 0; //начальный сдвиг

        while (locate(charImg, charX, charY, charRatio, obsImg, obsX, obsY, obsRatio) && steps < maxPush) {//пока есть столкновение и отход в пределах окейного
            charX += stepX;
            charY += stepY;
            steps++;//кол-во шагов
        }

        return new Point(charX, charY);//возращает 2 координыты перса
    }
}

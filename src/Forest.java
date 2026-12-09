import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Forest extends LocationBase {
    private int visit_count = 0;

    private final int necto_width = 86;
    private final int necto_height = 116;
    private final int necto_minx = 100;
    private final int necto_miny = 750;
    public final int hina_width = 82;
    public final int hina_height = 98;
    public final int hina_bok_width = 86;

    private BufferedImage nekto_migi, fon_forest, nekto_hida, tochka, hina_ushi, hina_mae, hina_migi, hina_hida,aki_mae;

    // Объявляем поля здесь, но создаем объекты в конструкторе после загрузки картинок
    private MoveBase hina;
    private MoveBase nekto;
    private List<MoveBase> obstacles = new ArrayList<>();

    private int poza = 0;
    private int k = 0; // индикатор текущего диалога
    private int t;     // y-координата точки

    private NektoLocationFinishListener finishListener;

    public Forest() throws IOException {
        // 1. Сначала загружаем все изображения
        nekto_migi = ImageIO.read(new File("src\\inhren\\nekto_migi.png"));
        nekto_hida = ImageIO.read(new File("src\\inhren\\nekto_hida.png"));
        aki_mae = ImageIO.read(new File("src\\inhren\\aki_mae.png"));
        fon_forest = ImageIO.read(new File("src\\inhren\\fon_forest_beta.png"));
        tochka = ImageIO.read(new File("src\\inhren\\tochka.png"));
        hina_ushi = ImageIO.read(new File("src\\inhren\\hina_2ushi.png"));
        hina_mae = ImageIO.read(new File("src\\inhren\\hina_mae.png"));
        hina_migi = ImageIO.read(new File("src\\inhren\\hina_migi.png"));
        hina_hida = ImageIO.read(new File("src\\inhren\\hina_hida.png"));

        // 2. Теперь создаем персонажа и препятствия (картинки уже не null!)
        hina = new MoveBase(900, 963 - 30, hina_ushi,0.3);
        nekto = new MoveBase(necto_minx, necto_miny, nekto_migi,0.3);

        // 3. Добавляем все препятствия в список
        obstacles.add(nekto);
        obstacles.add(new MoveBase(1700, 630, aki_mae));
        // Сюда можно добавлять другие объекты: obstacles.add(new MoveBase(x, y, img));

        addKeyListener(kl);
    }

    private KeyListener kl = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            int code = e.getKeyCode();

            if (k == 0) {
                switch (code) {
                    case KeyEvent.VK_RIGHT -> handleMove(hina_migi, SPEED, 0);
                    case KeyEvent.VK_LEFT  -> handleMove(hina_hida, -SPEED, 0);
                    case KeyEvent.VK_UP    -> handleMove(hina_ushi, 0, -SPEED);
                    case KeyEvent.VK_DOWN  -> handleMove(hina_mae, 0, SPEED);
                }
                repaint();
            }

            if (code == KeyEvent.VK_SPACE) {//хрень скатанная с stsrs
                // Начало диалога
            } else if (code == KeyEvent.VK_DOWN && k == 2) {
                k = 3;
                t = 810;
                repaint();
            } else if (code == KeyEvent.VK_UP && k == 3) {
                k = 2;
                t = 745;
                repaint();
            } else if (code == KeyEvent.VK_ENTER) {
                if (k == 1) {
                    k = 2;
                    t = 745;
                    repaint();
                } else if (k == 2 || k == 3) {
                    k = 4;

                    repaint();
                } else if (k == 4) {
                    visit_count += 1;
                    finishLocation(visit_count);
                }
            } else if (code == KeyEvent.VK_L) {//тестовая хрень
                System.out.println(hina.getX() + " " + hina.getY() + " хиня лох");
                nekto.setX(500);
                nekto.setImg(nekto_hida);

            }
        }
    };

    private void handleMove(BufferedImage newImg, int dx, int dy) {
        BufferedImage nowImg = hina.getImg();

        //если поворотик
        if (nowImg != newImg) {
            boolean wasSide = (nowImg == hina_migi || nowImg == hina_hida);//боковой хиня щас
            boolean isSide = (newImg == hina_migi || newImg == hina_hida);// будет

            // смещение хини при смене прямого и бокового из-за разницы в ширине
            if (isSide && !wasSide) {
                hina.setX(hina.getX() + 2);
            } else if (!isSide && wasSide) {
                hina.setX(hina.getX() - 2);
            }

            hina.setImg(newImg);

            // Выталкивание персонажа, если при повороте зона его ног задела препятствие

            Point safePos = Norm_locate.resolveAllCollisions(
                    newImg, hina.getX(), hina.getY(), hina.getFootRatio(), obstacles, dx, dy
            );
            hina.setX(safePos.x);
            hina.setY(safePos.y);
            return;
        }

        // следующие координаты, если все ок
        int nextX = hina.getX() + dx;
        int nextY = hina.getY() + dy;

        boolean inBounds = nextX > 8 && (nextX + newImg.getWidth() < 1920) &&
                nextY > 0 && (nextY + newImg.getHeight() < 1050);// проверка, не выходит ли персонажик за пределы карты

        if (inBounds && !Norm_locate.checkAnyCollision(newImg, nextX, nextY, hina.getFootRatio(), obstacles)) {//если не выходит за карту и не сталкивается с кем-то
            hina.move(dx, dy);
        }
    }

    private void finishLocation(int result) {
        if (finishListener != null) {
            finishListener.onLocationFinished(getLocationId(), result);
        }
    }

    public void setFinishListener(NektoLocationFinishListener listener) {
        finishListener = listener;
    }

    @Override
    public String getLocationId() {
        return "Forest";
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(fon_forest, 0, 0, null);

        List<MoveBase> renderList = new ArrayList<>(obstacles);// новый лист, чтобы добавить туда хину для отрисовки
        renderList.add(hina);//+хина

        // 2. Сортировка по координате ног
        renderList.sort((a, b) -> {//если возвращает <0, то индекс a < индекса b, если >0, то индекс a >b, если =0, то как и было
            int bottomA = a.getY() + a.getImg().getHeight();
            int bottomB = b.getY() + b.getImg().getHeight();
            return Integer.compare(bottomA, bottomB);//сравнивает целые чиселки a>b=>1, = =>0, < =>-1
        });

        // отрисовка в правильном порядке
        for (MoveBase obj : renderList) {// в порядке от меньшего индекса к большему
            g.drawImage(obj.getImg(), obj.getX(), obj.getY(), null);
        }
    }
}

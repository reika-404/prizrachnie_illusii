import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Stars extends LocationBase {
    private int visit_count = 0;
    private boolean enter_clicked = false;

    private static final int stars_w = 4040;
    private static final int stars_h = 2360;
    private static final int nekto_x = 1974;
    private static final int nekto_y = 1151;

    private BufferedImage stars_fon, fon2, big_stars;

    private MoveBase stars = new MoveBase(-1100, -1640);
    private MoveBase nekto ;

    private final List<MoveBase> obstacles = new ArrayList<>();
    private int k;

    private NektoLocationFinishListener finishListener;

    @Override
    protected void finishLocation() {
        if (finishListener != null) {
            visit_count++;
            finishListener.onLocationFinished(getLocationId(), visit_count);
        }
    }

    public void setFinishListener(NektoLocationFinishListener listener) {
        finishListener = listener;
    }


    public Stars(Set<String> flags) throws IOException {
        super(flags);
        stars_fon = ImageIO.read(new File("src\\inhren\\stars_fon.png"));
        fon2 = ImageIO.read(new File("src\\inhren\\fon2.png"));
        big_stars = combineImages(stars_fon);


        nekto = new MoveBase(0, 0,nekto_mae,0.4,nekto_mae,nekto_ushi,nekto_migi,nekto_hida);
        obstacles.add(nekto);
        updateNektoPosition();
        npcs.add(new TalkableNpc("Некто", nekto, 100, buildNektoDialog(),false));

        mainCharacter = new MoveBase(900, 500,lin_ushi,0.1);
        dialogBox.start("Некто","...Линь, ты опять потерялся..");
        addKeyListener(kl);
    }


    private void updateNektoPosition() {
        int nx = (stars.getX() + nekto_x) % stars_w;//координата х первого некто отн левого края
        if (nx < -nekto_mae.getWidth()) nx += stars_w;//если некто оказался невидим слева, появляется правый некто

        int ny = (stars.getY() + nekto_y) % stars_h;//координата первого у некто отн левого края
        if (ny < -nekto_mae.getHeight()) ny += stars_h;//аналогично

        //новые координаты
        nekto.setX(nx);
        nekto.setY(ny);
    }

    private void handleMove(BufferedImage targetSprite, int starDx, int starDy) {
        BufferedImage currentSprite = mainCharacter.getImg();

        // Поворот на месте
        if (currentSprite != targetSprite) {
            boolean wasSide = (currentSprite == lin_migi || currentSprite == lin_hida);
            boolean isSide = (targetSprite == lin_migi || targetSprite == lin_hida);

            if (isSide && !wasSide) {
                mainCharacter.setX(mainCharacter.getX() + 13);
            } else if (!isSide && wasSide) {
                mainCharacter.setX(mainCharacter.getX() -13);
            }

            mainCharacter.setImg(targetSprite);

            Point safePos = Norm_locate.resolveAllCollisions(
                    targetSprite, mainCharacter.getX(), mainCharacter.getY(), mainCharacter.getFootRatio(),
                    obstacles, -starDx, -starDy
            );
            mainCharacter.setX(safePos.x);
            mainCharacter.setY(safePos.y);
            return;
        }

        // Шаг вперёд
        int testLinX = mainCharacter.getX() - starDx;
        int testLinY = mainCharacter.getY() - starDy;

        if (!Norm_locate.checkAnyCollision(targetSprite, testLinX, testLinY, mainCharacter.getFootRatio(), obstacles)) {
            int nextStarX = stars.getX() + starDx;
            int nextStarY = stars.getY() + starDy;

            if (nextStarX < -6160) nextStarX += stars_w;
            if (nextStarX > 0) nextStarX -= stars_w;

            if (nextStarY < -3640) nextStarY += stars_h;
            if (nextStarY > 0) nextStarY -= stars_h;

            stars.setX(nextStarX);
            stars.setY(nextStarY);
            updateNektoPosition();
        }
    }

    private KeyListener kl = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            k++;
            int code = e.getKeyCode();

            if (!is_in_dialog && enter_clicked) {
                switch (code) {
                    case KeyEvent.VK_RIGHT -> handleMove(lin_migi, -SPEED, 0);
                    case KeyEvent.VK_LEFT  -> handleMove(lin_hida, SPEED, 0);
                    case KeyEvent.VK_UP    -> handleMove(lin_ushi, 0, SPEED);
                    case KeyEvent.VK_DOWN  -> handleMove(lin_mae, 0, -SPEED);
                    case KeyEvent.VK_SPACE -> startDialog();
                }
                repaint();
            }
            else if (enter_clicked) {//диалог
                updateChoiceSelection(code);
                if (code == KeyEvent.VK_ENTER) {//прекращает набор буковок в фразе
                    if (!dialogBox.isFinished()) {
                        dialogBox.skipAnimation();
                    }
                    else {
                        advanceDialog();
                        toHina();
                    }
                }
                repaint();
            }
            else if (code == KeyEvent.VK_ENTER) {
                enter_clicked = true;
                repaint();
            }


        }
    };

    private void toHina() {
        if (flags.contains("линь теперь хиня")) {;
             mainCharacter.setImg(hina_ushi1);
            mainCharacter.setX(mainCharacter.getX() - 10);
            mainCharacter.setY(mainCharacter.getY() + 20);
        }

    }


    private DialogNode buildNektoDialog() {
        DialogNode first = new DialogNode("Здравствуй, Линь. Это поможет тебе воссоединиться с друзьями.");
        DialogNode next = new DialogNode("(Протягивает белую ткань, она чем-то напоминает простыню)", true);
        DialogNode end = new DialogNode("Удачи тебе, Хината!");
        first.choice1 = next;
        next.choice1=end;
        next.choice2=end;
        end.flagToAdd = "линь теперь хиня";
        end.finishesLocationChoice1 = true;
        return first;
    }

    @Override
    public String getLocationId() {
        return "Stars";
    }

    private BufferedImage combineImages(BufferedImage img1) {
        BufferedImage combined = new BufferedImage(8080, 4720, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = combined.createGraphics();

        g2.drawImage(img1, 0, 0, stars_w, stars_h, null);
        g2.drawImage(img1, stars_w, 0, stars_w, stars_h, null);
        g2.drawImage(img1, 0, stars_h, stars_w, stars_h, null);
        g2.drawImage(img1, stars_w, stars_h, stars_w, stars_h, null);
        g2.dispose();

        return combined;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (enter_clicked) {
            if (big_stars != null) {
                g.drawImage(big_stars, stars.getX(), stars.getY(), 8080, 4720, this);
            }


            if(mainCharacter.getY()+ mainCharacter.getImg().getHeight()>nekto.getY()+nekto.getImg().getHeight()*(1-nekto.getFootRatio())) {
                g.drawImage(nekto.getImg(), nekto.getX(), nekto.getY(), null);
                g.drawImage(mainCharacter.getImg(), mainCharacter.getX(), mainCharacter.getY(), null);
            }
            else {
                g.drawImage(mainCharacter.getImg(), mainCharacter.getX(), mainCharacter.getY(), null);
                g.drawImage(nekto.getImg(), nekto.getX(), nekto.getY(), null);
            }

            int x =275, y=650;
            if (k >= 2 && k < 50) dialogBox.draw(g,x,y,600,dialogFont,nameFont, brown,cream,cream);

            drawDialog(g, x, y, "   принять\n   принять");

        } else {
            g.drawImage(fon2, 0, 0, 1920, 1080, null);
        }
    }
}
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;

public class Forest extends LocationBase {
    private final int necto_minx = 100;
    private final int necto_miny = 750;
    private Font dialogFont;//шрифт
    private DialogBox dialogBox;

    private BufferedImage fon_forest,hina_mae,hina_ushi,hina_migi,hina_hida;


    private MoveBase hina;
    private MoveBase nekto;
    private MoveBase aki;
    private List<TalkableNpc> npcs = new ArrayList<>(); //персонажи, с которыми можно побазарить
    private List<MoveBase> obstacles = new ArrayList<>();
    private Set<String> flags = new HashSet<>();//хранилище данных в единственном числе
    private DialogNode currentDialog = null; // есть ли диалог
    private int selectedChoice = 1;

    private boolean is_in_dialog = false; // индикатор нахождения в диалоге

    private BaseLocationFinishListener finishListener;

    public Forest() throws IOException {
        dialogFont = FontExample.loadCustomFont("/inhren/shrift.ttf", 45f);
        dialogBox = new DialogBox(35, this::repaint);

        fon_forest = ImageIO.read(new File("src\\inhren\\fon_forest_beta.png"));

        hina_mae= hina_mae1;
        hina_ushi=hina_ushi1;
        hina_migi=hina_migi1;
        hina_hida=hina_hida1;


        hina = new MoveBase(900, 963 - 30, hina_ushi,0.3);
        nekto = new MoveBase(necto_minx, necto_miny, nekto_migi,0.3);
        aki = new MoveBase(1700, 630, aki_mae,0.3);

       // Добавление препятствий в список
        obstacles.add(nekto);
        obstacles.add(aki);
        //obstacles.add(new MoveBase(1700, 630, aki_mae));
        npcs.add(new TalkableNpc(aki, 100, buildAkiDialog()));
        npcs.add(new TalkableNpc(nekto, 100, buildNektoDialog()));

        addKeyListener(kl);
    }

    private KeyListener kl = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            int code = e.getKeyCode();

            if (!is_in_dialog) {
                switch (code) {
                    case KeyEvent.VK_RIGHT -> handleMove(hina_migi, SPEED, 0);
                    case KeyEvent.VK_LEFT  -> handleMove(hina_hida, -SPEED, 0);
                    case KeyEvent.VK_UP    -> handleMove(hina_ushi, 0, -SPEED);
                    case KeyEvent.VK_DOWN  -> handleMove(hina_mae, 0, SPEED);
                    case KeyEvent.VK_SPACE -> startDialog();
                    case KeyEvent.VK_L -> { System.out.println(hina.getX() + " " + hina.getY() + " хиня лох");
                        nekto.setX(500);
                        nekto.setImg(nekto_hida); }
                }
                repaint();
            }
            else {//диалог
                if (currentDialog.has_choice) { // Если сейчас окно с выбором
                    if (code == KeyEvent.VK_UP)   selectedChoice = 1;
                    if (code == KeyEvent.VK_DOWN) selectedChoice = 2;
                }
                if (code == KeyEvent.VK_ENTER) {//прекращает набор буковок в фразе
                    if (!dialogBox.isFinished()) {
                        dialogBox.skipAnimation();
                    }
                    else {
                        advanceDialog();
                        updateHinaSprites();//добавление венка хинате
                    }
                }

            }


            repaint();
        }
    };

    private void updateHinaSprites() {
        if (flags.contains("хиня с венком")) {
            BufferedImage cur = hina.getImg();

            if (cur == hina_mae) hina.setImg(hina_mae_venok);
            else if (cur == hina_ushi) hina.setImg(hina_ushi_venok);
            else if (cur == hina_migi) hina.setImg(hina_migi_venok);
            else if (cur == hina_hida) hina.setImg(hina_hida_venok);

            hina_mae = hina_mae_venok;
            hina_ushi = hina_ushi_venok;
            hina_migi = hina_migi_venok;
            hina_hida = hina_hida_venok;
        }

    }

    //Диалоги!

    //на данный момент в текущем диалоге уже показан текст и запомнен флаг (это делается по первому входу в диалог)
    //это переход к следующему диалогу (или к завершению локации)
    //в новом диалоге сразу показываем текст и запоминаем флаг
    private void advanceDialog() {
        // Если эта реплика должна завершить локацию
        if (currentDialog.finishesLocation) {
            currentDialog = null;
            finishLocation();
            return;
        }
        // Переход на следующую картинку
        if (currentDialog.choice1 != null) {
            currentDialog = (selectedChoice == 1) ? currentDialog.choice1 : currentDialog.choice2;
            selectedChoice = 1;
        } else {
            currentDialog = currentDialog.next;
        }

        if (currentDialog != null) {
            if (currentDialog.flagToAdd != null) {
                flags.add(currentDialog.flagToAdd);
            }
            dialogBox.start("имя npc", currentDialog.text);
        } else {
            is_in_dialog = false;
        }
    }

    private void startDialog()
    {
        for (TalkableNpc npc : npcs) {
            if (canTalkTo(npc.npc(), npc.max_dist()))
            {
                currentDialog = npc.first_dialog();
                if (currentDialog != null)
                {
                    selectedChoice = 1;
                    is_in_dialog = true;
                    if (currentDialog.flagToAdd != null) {//ели есть флаг - добавить
                        flags.add(currentDialog.flagToAdd);
                    }
                    dialogBox.start("имя npc", currentDialog.text);
                }
                break;
            }
        }
    }

    private boolean canTalkTo(MoveBase npc, int maxDist) {
        int hx = hina.getX() + hina.getImg().getWidth() / 2;
        //int hy = hina.getY() + hina.getImg().getHeight();
        int hy = hina.getY() + hina.getImg().getHeight()*(int)(1-hina.getFootRatio()/2);

        int nx = npc.getX() + npc.getImg().getWidth() / 2;
        //int ny = npc.getY() + npc.getImg().getHeight();
        int ny = npc.getY() + npc.getImg().getHeight()*(int)(1-npc.getFootRatio()/2);

        int dx = nx - hx;
        int dy = ny - hy;

        if (dx * dx + dy * dy > maxDist * maxDist) {
            return false;
        }

        BufferedImage imj = hina.getImg();
        if (imj == hina_migi && dx > 0 && Math.abs(dx) >= Math.abs(dy)) return true;
        if (imj == hina_hida && dx < 0 && Math.abs(dx) >= Math.abs(dy)) return true;
        if (imj == hina_mae  && dy > 0 && Math.abs(dy) >= Math.abs(dx)) return true;
        if (imj == hina_ushi && dy < 0 && Math.abs(dy) >= Math.abs(dx)) return true;

        return false;
    }


    private DialogNode buildAkiDialog() {

       DialogNode first = new DialogNode("Приветик, Хиня! Смотри, какой я красивый венок сделала!");
        DialogNode next = new DialogNode("Слушай, а хочешь и тебе сделаю?", true);
        first.next = next;
        DialogNode next_choice1 = new DialogNode("Вау, как миленько получилось, ты прям настоящее солнышко!");
        DialogNode next_choice2 = new DialogNode("Ну ладно, можешь вернутся, если передумаешь... наверно");
        next.choice1 = next_choice1;
        next.choice2 = next_choice2;
        next_choice1.flagToAdd = "хиня с венком";
        next_choice2.flagToAdd ="talked_aki1" ;
        return first;
    }

    
    private DialogNode buildNektoDialog() {

        DialogNode first = new DialogNode("nekto2_rech1  хиня лох лох лох лохлох лох лх лох лох л хл хлолх лох!");
        DialogNode next = new DialogNode("nekto2_rech2", true);
        first.next = next;
        next.flagToAdd = "talked_nekto";
        return first;
    }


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


    private void finishLocation() {
        if (finishListener != null) {
            finishListener.onLocationFinished(getLocationId());
        }
    }

    public void setFinishListener(BaseLocationFinishListener listener) {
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
         int x =275, y=650;

        if (currentDialog != null) {

          dialogBox.draw(g,  x, y, 600,
                  dialogFont,dialogFont, dark_brown, cream, cream);

            if (currentDialog.has_choice) {
                //dialogBox.easydraw(g,"   да\n   нет", x+dialogBox.getWidth()+10,dialogBox.getBoxY(),dialogFont, brown, cream, cream);
                dialogBox.specialeasydraw(g,"   да\n   нет", dialogFont, dark_brown, cream, cream);
                int pointY = (selectedChoice == 1) ? dialogBox.getBoxY()+40 : dialogBox.getBoxY()+80;
                g.drawImage(tochka, x+dialogBox.getWidth()+30, pointY, null); //  X точки
            }
        }
    }
}

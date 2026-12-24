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

    private BufferedImage fon_forest;//,hina_mae,hina_ushi,hina_migi,hina_hida;

    private MoveBase nekto,aki,raku,yue,aoba,ryu;

    private List<MoveBase> obstacles = new ArrayList<>();

    private BaseLocationFinishListener finishListener;

    public Forest(Set<String> flags) throws IOException {
        super(flags);

        fon_forest = ImageIO.read(new File("src\\inhren\\fon_forest_beta.png"));

        hina_mae= hina_mae1;
        hina_ushi=hina_ushi1;
        hina_migi=hina_migi1;
        hina_hida=hina_hida1;


        mainCharacter = new MoveBase(900, 963 - 30, hina_ushi,0.3);
        nekto = new MoveBase(necto_minx, necto_miny, nekto_migi,0.3,nekto_mae,nekto_ushi,nekto_migi,nekto_hida);
        aki = new MoveBase(1700, 600, aki_mae,0.3,aki_mae,aki_ushi,aki_migi,aki_hida);
        raku = new MoveBase(1240, 170, raku_mae,0.3);
        yue = new MoveBase(1250, 750, yue_ushi,0.3);
        aoba = new MoveBase(1260, 500, aoba_migi,0.3);
        ryu = new MoveBase(1670, 150,ryu_mae,0.3);

       // Добавление препятствий в список
        obstacles.add(nekto);
        obstacles.add(aki);
        obstacles.add(raku);
        obstacles.add(yue);
        obstacles.add(aoba);
        obstacles.add(ryu);
        //obstacles.add(new MoveBase(1700, 630, aki_mae));
        npcs.add(new TalkableNpc("Акира", aki, 100, buildAkiDialog(), true));
        npcs.add(new TalkableNpc("Некто", nekto, 100, buildNektoDialog(),false));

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
                    case KeyEvent.VK_L -> { System.out.println(mainCharacter.getX() + " " + mainCharacter.getY() + " хиня лох");
                        nekto.setX(500);
                        nekto.setImg(nekto_hida); }
                }
               // repaint();
            }
            else {//диалог
                updateChoiceSelection(code);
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
            BufferedImage cur = mainCharacter.getImg();

            if (cur == hina_mae) mainCharacter.setImg(hina_mae_venok);
            else if (cur == hina_ushi) mainCharacter.setImg(hina_ushi_venok);
            else if (cur == hina_migi) mainCharacter.setImg(hina_migi_venok);
            else if (cur == hina_hida) mainCharacter.setImg(hina_hida_venok);

            hina_mae = hina_mae_venok;
            hina_ushi = hina_ushi_venok;
            hina_migi = hina_migi_venok;
            hina_hida = hina_hida_venok;
        }

    }




    private DialogNode buildAkiDialog() {
      //  if (flags.contains("talked_aki")) {
      //      return new DialogNode(dlg_aki_repeat); // Если уже говорили раньше
      //  }
       DialogNode first = new DialogNode("Приветик, Хиня! Смотри, какой я красивый венок сделала!");
        DialogNode next = new DialogNode("Слушай, а хочешь и тебе сделаю?", true);
        first.choice1 = next;
        DialogNode next_choice1 = new DialogNode("Вау, как миленько получилось, ты прям настоящее солнышко!");
        DialogNode next_choice2 = new DialogNode("Ну ладно, можешь вернутся, если передумаешь... наверно");
        next.choice1 = next_choice1;
        next.choice2 = next_choice2;
        next_choice1.flagToAdd = "хиня с венком";
        next_choice2.flagToAdd ="talked_aki1" ;
        return first;
    }

    
    private DialogNode buildNektoDialog() {
        // Вариант 1: Хина УЖЕ поговорила с Аки до этого
//        if (flags.contains("talked_aki")) {
//            DialogNode special = new DialogNode(dlg_nekto_after_aki);
//            special.finishesLocation = true; // После этой реплики переход на следующую локацию
//            return special;
//        }

        DialogNode first = new DialogNode("Странное дело: на том берегу твои друзья, а ты  почему-то за меня цепляешься...");
        DialogNode next = new DialogNode("Ты хочешь покинуть это место?", true);
        first.choice1 = next;
        next.flagToAdd = "talked_nekto";
        next.finishesLocationChoice1 = true;
        return first;
    }

    private DialogNode buildRakuDialog() {
        //  if (flags.contains("talked_aki")) {
        //      return new DialogNode(dlg_aki_repeat); // Если уже говорили раньше
        //  }
        DialogNode first = new DialogNode(" О, Хината... Спасибо тебе за рис и вкусняшки! Можешь попросить остальных поторопиться с оставшимися ингридиентами.");
        DialogNode end2 = new DialogNode("Еще раз спасибо. Теперь за то, что принес все остальное. Что бы я без тебя делал.");
        DialogNode chto = new DialogNode("Эм... мне еще нужн(а/ы) *название*");
        DialogNode end = new DialogNode( "О, Хината... Спасибо за ингредиенты для ужина!");

        return first;
    }


    private void handleMove(BufferedImage newImg, int dx, int dy) {
        BufferedImage nowImg = mainCharacter.getImg();

        //если поворотик
        if (nowImg != newImg) {
            boolean wasSide = (nowImg == hina_migi || nowImg == hina_hida);//боковой хиня щас
            boolean isSide = (newImg == hina_migi || newImg == hina_hida);// будет

            // смещение хини при смене прямого и бокового из-за разницы в ширине
            if (isSide && !wasSide) {
                mainCharacter.setX(mainCharacter.getX() + 2);
            } else if (!isSide && wasSide) {
                mainCharacter.setX(mainCharacter.getX() - 2);
            }

            mainCharacter.setImg(newImg);

            // Выталкивание персонажа, если при повороте зона его ног задела препятствие

            Point safePos = Norm_locate.resolveAllCollisions(
                    newImg, mainCharacter.getX(), mainCharacter.getY(), mainCharacter.getFootRatio(), obstacles, dx, dy
            );
            mainCharacter.setX(safePos.x);
            mainCharacter.setY(safePos.y);
            return;
        }

        // следующие координаты, если все ок
        int nextX = mainCharacter.getX() + dx;
        int nextY = mainCharacter.getY() + dy;

        boolean inBounds = nextX > 8 && (nextX + newImg.getWidth() < 1920) &&
                nextY > 0 && (nextY + newImg.getHeight() < 1050);// проверка, не выходит ли персонажик за пределы карты

        if (inBounds && !Norm_locate.checkAnyCollision(newImg, nextX, nextY, mainCharacter.getFootRatio(), obstacles)) {//если не выходит за карту и не сталкивается с кем-то
            mainCharacter.move(dx, dy);
        }
    }

    @Override
    protected void finishLocation() {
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
        renderList.add(mainCharacter);//+хина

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

        drawDialog(g, x, y, "   да\n   нет");
    }
}

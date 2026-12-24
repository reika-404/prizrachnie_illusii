import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class LocationBase extends JPanel {
    protected static final Font dialogFont = FontExample.loadCustomFont("/inhren/shrift.ttf", 45f);;//шрифт
    protected static final Font nameFont = FontExample.loadCustomFont("/inhren/name_shrift.ttf", 30f);
    protected static final int SPEED = 5;
    protected static final Color brown = new Color(112, 63, 55);
    protected static final Color cream = new Color(246, 228, 189);
    protected static final BufferedImage tochka, hina_mae1, hina_ushi1, hina_migi1, hina_hida1,
            hina_mae_venok,hina_ushi_venok, hina_migi_venok,hina_hida_venok,
            nekto_mae,nekto_ushi, nekto_migi, nekto_hida,
            aki_mae,aki_ushi,aki_migi,aki_hida,
            raku_mae,raku_ushi,raku_migi,raku_hida,
            yue_mae,yue_ushi,yue_migi,yue_hida,
            aoba_mae,aoba_ushi,aoba_migi,aoba_hida,
            ryu_mae,ryu_ushi,ryu_migi,ryu_hida,
            lin_mae,lin_ushi,lin_migi,lin_hida;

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

            lin_ushi = ImageIO.read(new File("src\\inhren\\lin_ushi.png"));
            lin_mae = ImageIO.read(new File("src\\inhren\\lin_2mae.png"));
            lin_migi = ImageIO.read(new File("src\\inhren\\lin_2migi.png"));
            lin_hida = ImageIO.read(new File("src\\inhren\\lin_2hida.png"));


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected BufferedImage hina_mae,hina_ushi,hina_migi,hina_hida;

    protected Set<String> flags;

    protected LocationBase(Set<String> flags) {
        setFocusable(true);
        this.flags = flags;
        dialogBox = new DialogBox(35, this::repaint);
    }

    protected void finishLocation() {}

    //имя локации для CardLayout
    public abstract String getLocationId();

    ///
//    private Font dialogFont;//шрифт
    protected DialogBox dialogBox;
    protected List<TalkableNpc> npcs = new ArrayList<>(); //персонажи, с которыми можно побазарить

    protected DialogNode currentDialog = null; // есть ли диалог
    protected int selectedChoice = 1;
    private String currentName = "имя npc";
    protected boolean is_in_dialog = false; // индикатор нахождения в диалоге

    protected MoveBase mainCharacter;

    //Диалоги!

    //на данный момент в текущем диалоге уже показан текст и запомнен флаг (это делается по первому входу в диалог)
    //это переход к следующему диалогу (или к завершению локации)
    //в новом диалоге сразу показываем текст и запоминаем флаг

    private boolean canTalkTo(MoveBase npc, int maxDist, boolean can_turn) {
        int hx = mainCharacter.getX() + mainCharacter.getImg().getWidth() / 2;
        //int hy = hina.getY() + hina.getImg().getHeight();
        int hy = mainCharacter.getY() + (int) (mainCharacter.getImg().getHeight()*(1- mainCharacter.getFootRatio()/2));

        int nx = npc.getX() + npc.getImg().getWidth() / 2;
        //int ny = npc.getY() + npc.getImg().getHeight();
        int ny = npc.getY() + (int) (npc.getImg().getHeight()*(1-npc.getFootRatio()/2));

        int dx = nx - hx;
        int dy = ny - hy;

        if (dx * dx + dy * dy > maxDist * maxDist) {
            return false;
        }

        BufferedImage imj = mainCharacter.getImg();
        if ((imj == hina_migi|| imj == lin_migi) && dx > 0 && Math.abs(dx) >= Math.abs(dy))return turn(npc,npc.getImgHida(),can_turn);
        if ((imj == hina_hida|| imj == lin_hida) && dx < 0 && Math.abs(dx) >= Math.abs(dy))return turn(npc,npc.getImgMigi(),can_turn) ;
        if ((imj == hina_mae|| imj == lin_mae)  && dy > 0 && Math.abs(dy) >= Math.abs(dx)) return turn(npc,npc.getImgUshi(),can_turn);
        if ((imj == hina_ushi|| imj == lin_ushi) && dy < 0 && Math.abs(dy) >= Math.abs(dx))return turn(npc,npc.getImgMae(),can_turn) ;


        return false;
    }
private boolean turn(MoveBase npc,BufferedImage newImg, boolean can_turn){
        if(can_turn){
          npc.turn(newImg);
          return true;
        }
        else if(npc.getImg()==newImg) return true;
        return false;
}

    protected void updateChoiceSelection(int code) {
        if (currentDialog.has_choice) { // Если сейчас окно с выбором
            if (code == KeyEvent.VK_UP)   selectedChoice = 1;
            if (code == KeyEvent.VK_DOWN) selectedChoice = 2;
        }
    }

    protected void advanceDialog() {
        // Переход на следующую картинку
        if (currentDialog.has_choice) {
            if ((currentDialog.finishesLocationChoice1 && (selectedChoice == 1)) ||
                    (currentDialog.finishesLocationChoice2 && (selectedChoice == 2))) {
                currentDialog = null;
                is_in_dialog = false;
                finishLocation();
                return;
            }
            currentDialog = (selectedChoice == 1) ? currentDialog.choice1 : currentDialog.choice2;
            selectedChoice = 1;
        } else {
            if (currentDialog.finishesLocationChoice1) {
                currentDialog = null;
                is_in_dialog = false;
                finishLocation();
                return;
            }
            currentDialog = currentDialog.choice1;
        }

        if (currentDialog != null) {
            if (currentDialog.flagToAdd != null) {
                flags.add(currentDialog.flagToAdd);
            }
            dialogBox.start(currentName, currentDialog.text);
        } else {
            is_in_dialog = false;
        }
    }

    protected void startDialog()
    {
        for (TalkableNpc npc : npcs) {
            if (canTalkTo(npc.npc(), npc.max_dist(),npc.can_turn()))
            {
                currentDialog = npc.first_dialog();
                if (currentDialog != null)
                {
                    selectedChoice = 1;
                    is_in_dialog = true;
                    if (currentDialog.flagToAdd != null) {//ели есть флаг - добавить
                        flags.add(currentDialog.flagToAdd);
                    }
                    currentName = npc.name();
                    dialogBox.start(currentName, currentDialog.text);
                }
                break;
            }
        }
    }

    protected void drawDialog(Graphics g, int x, int y, String choice_str) {
        if (currentDialog != null) {

            dialogBox.draw(g, x, y, 600,
                    dialogFont,nameFont, brown, cream, cream);

            if (currentDialog.has_choice) {
                //dialogBox.easydraw(g,"   да\n   нет", x+dialogBox.getWidth()+10,dialogBox.getBoxY(),dialogFont, brown, cream, cream);
                dialogBox.specialeasydraw(g,choice_str, dialogFont, brown, cream, cream);
                int pointY = (selectedChoice == 1) ? dialogBox.getBoxY()+40 : dialogBox.getBoxY()+80;
                g.drawImage(tochka, x +dialogBox.getWidth()+30, pointY, null); //  X точки
            }
        }
    }
};


import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Nekto extends LocationBase {
    private int visit_count = 0;
    private boolean enter_clicked = false;
    private final int necto_width = 108;
    private final int necto_height =116;
    private final int necto_minx=900;
    private final int necto_miny = 500;

    private Lin1 lin = new Lin1(900,933 -433);
    private MoveBase stars =new MoveBase(-1060-40,-640-800-200);
    private Zone_Stars l1 ;
    private Zone_Stars l2 ;

    private BufferedImage nekto_mae, stars_fon, fon2,nekto1_rech0,nekto1_rech1,nekto1_rech2,nekto1_rech3,prinyat,tochka, hina_ushi, big_stars;

    private int poza =0;
    private  int rech =0; // хрень, показывающая, какой диалог рисовать
    private  int t;// y координата точки
    private int k;


    private NektoLocationFinishListener finishListener;//объект, удолетворяющий интерфейсу.

    private void finishLocation() {
        if (finishListener != null) {
            finishListener.onLocationFinished(getLocationId(), visit_count);// передеча инфы
        }
    }

    //реагирование на уход из локации
    public void setFinishListener(NektoLocationFinishListener listener) {// делает finishlistner
        finishListener = listener;
    }



    private KeyListener kl = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            k++;
            l1=new Zone_Stars(stars.getX()+1060+914,0,stars.getY()+640+511);
            l2=new Zone_Stars(stars.getX()+1060+914,13,stars.getY()+640+511);

            if (e.getKeyCode() == KeyEvent.VK_RIGHT && rech ==0)
            {
                if (!l2.location1(lin.getX()+SPEED, lin.getY()) && poza ==2) {
                    //бесконечное хождение
                    if (stars.getX() - SPEED < -6160) {
                        // System.out.println(stars.getX());
                        System.out.println(lin.getX());
                        stars.setX(stars.getX() +4040);

                        // System.out.println(stars.getX());
                    } else  {
                        stars.move(-SPEED, 0);
                    }


                    // конец его



                }
                if(poza !=2 && poza !=3){lin.setX(lin.getX()+13);}
                poza =2;
                repaint();
            }
            else if (e.getKeyCode() == KeyEvent.VK_LEFT && rech ==0) {
                if (!l2.location1(lin.getX()-SPEED, lin.getY()) &&poza ==3)
                {
                    //бесконечное хождение
                    if (stars.getX() + SPEED > 0) {

                        stars.setX(-4040 +stars.getX());
                    }
                    else  {
                        stars.move(SPEED, 0);
                    }


                    // конец его



                }

                if(poza !=2 && poza !=3){lin.setX(lin.getX()+13);}
                poza =3;
                repaint();
            } else if (e.getKeyCode() == KeyEvent.VK_UP && rech ==0)
            {
                if (!l1.location1(lin.getX(), lin.getY()-SPEED)&& poza ==0) {
                    //бесконечное хождение
                    if (stars.getY() + SPEED > 0) {
                        stars.setY(-2360 +stars.getY());
                    } else  {
                        stars.move(0, SPEED);
                    }


                    // конец его


                }

                if(poza !=0 && poza !=1){lin.setX(lin.getX()-13);}
                poza =0;
                repaint();
            } else if (e.getKeyCode() == KeyEvent.VK_DOWN && rech ==0) {
                if (!l1.location1(lin.getX(), lin.getY()+SPEED) && poza ==1) {
                    //бесконечное хождение
                    if (stars.getY() - SPEED < -3640) {
                        stars.setY( stars.getY() + 2360);
                    } else {
                        stars.move(0, -SPEED);
                    }


                    // конец его


                }
                //else System.out.println(stars.getY()+  " hren down");

                if(poza !=0 && poza !=1){lin.setX(lin.getX()-13);}
                poza =1;
                repaint();
            }
            else if (e.getKeyCode() == KeyEvent.VK_SPACE)//начало диалога
            {
                if (l1.zone_rech(lin.getX(), lin.getY()+35) && poza==0)
                {
                    rech =1;
                    repaint();
                }

            }
            else if (e.getKeyCode() == KeyEvent.VK_DOWN && rech ==2)//точка вниз
            {
                rech =3;
                t=810+10;
                repaint();

            }
            else if (e.getKeyCode() == KeyEvent.VK_UP && rech ==3)//точка вверх
            {
                rech =2;
                t=745+10;
                repaint();

            }
            else if (e.getKeyCode() == KeyEvent.VK_ENTER)
            {
                if (!enter_clicked) // фон 2
                {
                    enter_clicked = true;
                    repaint();
                }
                // продолжение диалога
                if (rech ==1)
                {
                    rech =2;
                    t=745;
                    repaint();
                }

                else if (rech ==2 || rech ==3)
                {
                    rech =4;
                    poza=4;
                    lin.setY(lin.getY()+20);

                    repaint();
                }
                else if (rech ==4)
                {
                    visit_count += 1;
                    finishLocation();
                }
            }
            if (e.getKeyCode()==KeyEvent.VK_L){
                System.out.println( lin.getX()+" "+ lin.getY() +" линька лох" );
            }
            if (e.getKeyCode()==KeyEvent.VK_S){
                System.out.println( stars.getX()+" "+ stars.getY() +" звезды лохи" );
            }

        }
    };



    public Nekto() throws IOException {

        nekto_mae = ImageIO.read(new File("src\\inhren\\nekto_2mae.png"));
        stars_fon = ImageIO.read(new File("src\\inhren\\stars_nekto_fon.png"));
        fon2 = ImageIO.read(new File("src\\inhren\\fon2.png"));
        nekto1_rech0 = ImageIO.read(new File("src\\inhren\\nekto1_rech0.png"));
        nekto1_rech1 = ImageIO.read(new File("src\\inhren\\nekto1_rech1.png"));
        nekto1_rech2 = ImageIO.read(new File("src\\inhren\\nekto1_rech2.png"));
        nekto1_rech3 = ImageIO.read(new File("src\\inhren\\nekto1_rech3.png"));
        prinyat = ImageIO.read(new File("src\\inhren\\prinyat.png"));
        tochka = ImageIO.read(new File("src\\inhren\\black_star.png"));
        hina_ushi = ImageIO.read(new File("src\\inhren\\hina_2ushi.png"));
        big_stars = combineImages(stars_fon);
        // Добавляем слушатель клавиатуры
        addKeyListener(kl);
    }

    @Override
    public String getLocationId() { // передает id
        return "Nekto";
    }


    private BufferedImage combineImages(BufferedImage img1) {// создание одной картинки из 4-х одинаковых

        BufferedImage combined = new BufferedImage(8080,4720, BufferedImage.TYPE_INT_ARGB);
        Graphics g2 = combined.createGraphics();

        g2.drawImage(img1, 0, 0, 4040, 2360,  null);
        g2.drawImage(img1, 4040, 0, 4040, 2360,  null);
        g2.drawImage(img1, 0, 2360, 4040, 2360,  null);
        g2.drawImage(img1, 4040, 2360, 4040, 2360,  null);
        // Обязательное освобождение системных ресурсов графического контекста
        g2.dispose();

        return combined;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (enter_clicked)
        {

            if(big_stars != null) g.drawImage(big_stars, stars.getX(), stars.getY(),8080,4720,  this);

            //g.drawImage(nekto_mae, necto_minx,stars.getY()+640+ necto_miny, necto_width, necto_height, null);
            if (poza ==0)g.drawImage(lin.getLin_ushi() , lin.getX(), lin.getY(), null);
            if (poza ==1)g.drawImage(lin.getLin_mae() , lin.getX(), lin.getY(), null);
            if (poza ==2)g.drawImage(lin.getLin_migi() , lin.getX(), lin.getY(), null);
            if (poza ==3)g.drawImage(lin.getLin_hida() , lin.getX(), lin.getY(), null);
            if (poza ==4)g.drawImage(hina_ushi, lin.getX()-10, lin.getY(), null);
            if (k>=2 && k<50)g.drawImage(nekto1_rech0 , 275, 650, null);
            if (rech ==1)g.drawImage(nekto1_rech1 , 275, 650, null);
            if (rech ==2 || rech ==3){
                g.drawImage(nekto1_rech2 , 275, 650, null);
                g.drawImage(prinyat , 1440, 725, null);
                g.drawImage(tochka , 1480, t, null);
            }
            if (rech ==4)g.drawImage(nekto1_rech3 , 275, 650, null);

        }
        else
        {
            g.drawImage(fon2, 0, 0, 1920,1080, null);
        }
    }

};


import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Inventory extends JPanel {
    private final BufferedImage inv1, inv2,ris,star;
    private int star_width;
    private int star_height;
    private int star_x;
    private int star_y;


    private void initStar()
    {
        star_width=10;
        star_height=10;
        star_x=10;
        star_y=10;
    }

    public Inventory() throws IOException {
        initStar();
        setSize(500, 700);
         inv1= ImageIO.read(new File("src\\inhren\\inv1.png"));
         inv2= ImageIO.read(new File("src\\inhren\\inv2.png"));
         ris= ImageIO.read(new File("src\\inhren\\ris.png"));
         star= ImageIO.read(new File("src\\inhren\\white_star.png"));
        setFocusable(true);
        setVisible(false);
        addKeyListener(kl);
    }
    private KeyListener kl = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {


            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
              star_x+=30;
              repaint();
            }
        }
    };

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Масштабируем всю графику внутри панели
        g2.scale(2, 2);
        super.paintComponent(g);
        g2.drawImage(inv1, 0, 0, null);

        g2.drawImage(inv2, 270, 50, null);
        g2.drawImage(ris, 0, 50, null);

        g2.drawImage(star, star_x, star_y, star_width,star_height, null);

        //g2.drawImage(star, 285, 65, 15,15, null);
    }

    public void reset()
    {
        initStar();
        repaint();
    }
}

import javax.swing.*;
import java.awt.event.*;
import java.awt.CardLayout;
import java.io.IOException;
import java.util.*;

public class Game extends JFrame {
    private CardLayout cardLayout = new CardLayout();//преключения между панельками
    private JPanel locations;
    private final HashMap<String, LocationBase> locationsById = new HashMap<>();
    private LocationBase currentLocation;

    private Set<String> flags = new HashSet<>();//хранилище данных в единственном числе

    //тест переключения между панелями
    private int nektoVisited = 0;
    private int nekto1Visited = 0;

    private MouseListener vl = new MouseAdapter() {  // location
        @Override
        public void mouseClicked(MouseEvent e) {
            int a = e.getX();
            int b= e.getY();
            System.out.println(a + " " + b);
        }
    };

    private void addLocation(LocationBase location) {
        locationsById.put(location.getLocationId(), location);// становление в соответствие локации и ее имени
        locations.add(location, location.getLocationId());//добавление локации на панельку
    }

    private void switchToLocation(String locationId) {
        LocationBase nextLocation = locationsById.get(locationId); //возвращение локации по имени
        if (nextLocation != null) {
            cardLayout.show(locations, locationId);// показ локации, если есть
            nextLocation.requestFocusInWindow(); //передача ей фокуса
        }
        currentLocation = nextLocation;
    }

    private void handleNektoFinished(String id, int result) {//типо finishl
        nektoVisited = result;
        if (nektoVisited == 1)
        {
            System.out.println(flags.size()+" flags before forest");
            switchToLocation("Forest");
            System.out.println("Stars visited " + nektoVisited);
        }
        else
        {
            //switchToLocation("OpenEnd");
            System.out.println("Nekto visited " + nekto1Visited);
        }
    }

    private void handleForestFinished(String id) {
        switchToLocation("Stars"); //В НОВУЮ ЛОКАЦИЮ!!!!!
        System.out.println("Forest visited ");
        System.out.println(flags.size()+" flags added in forest");
    }

    public Game() {
        try {
            //setSize(920, 680);
            setSize(1920, 1180);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            locations = new JPanel(cardLayout);

            Stars stars = new Stars(flags);
            stars.setFinishListener(this::handleNektoFinished);// реакция на  завершение локации handleNektoFinished--это finishlistener
            addLocation(stars);

            Forest forest = new Forest(flags);
            forest.setFinishListener(this::handleForestFinished);
            addLocation(forest);


            Inventory inventory = new Inventory();
            inventory.setOpaque(false);


            JLayeredPane layeredPane = getLayeredPane();//еще один менеджер компоновки, можно показывать один объект над другим


            locations.setBounds(0, 0, getWidth(), getHeight());
            inventory.setBounds(500, 200, 900, 400);


            layeredPane.add(locations, JLayeredPane.DEFAULT_LAYER);// самый основной слой типо самый низ
            layeredPane.add(inventory, JLayeredPane.PALETTE_LAYER);// след слой



            /// ///////////////
            JRootPane rootPane = getRootPane();//
            InputMap inputMap = rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);// мап который ставит в соответствие кнопку и название действия
            ActionMap actionMap = rootPane.getActionMap();// мап который ставит в соответствие действие и название действия

// Нажатие X: показать p1 и передать фокус
            inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_X, 0), "showInventory");
            actionMap.put("showInventory", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {//метод выполнения действия
                     inventory.reset();
                    inventory.setVisible(true);

                inventory.requestFocusInWindow();//передача фокуса
                }
            });


            inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_Q, 0), "hideInventory");
            actionMap.put("hideInventory", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    inventory.setVisible(false);
                    if (currentLocation != null)//локация, которая щас
                    {
                        currentLocation.requestFocusInWindow();//передать фокус
                    }
                }
            });
        /// ///////////////////////////
            switchToLocation("Stars");
            setVisible(true);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении изображения4: " + e.getMessage());
        }
        catch (Error e) {
            System.err.println("Ошибка: " + e.getMessage());
            dispose();
        }
        addMouseListener(vl);
    }

}



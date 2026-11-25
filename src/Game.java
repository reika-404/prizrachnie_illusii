import javax.swing.*;
import java.awt.event.*;
import java.awt.CardLayout;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Game extends JFrame {
    private CardLayout cardLayout = new CardLayout();//преключения между панельками
    private JPanel locations;
    private final HashMap<String, LocationBase> locationsById = new HashMap<>();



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
    }

    private void handleNektoFinished(String id, int result) {//типо finishl
        if ("Nekto".equals(id))// id Nekto?
        {
            if(result==1){
                switchToLocation("Forest");
            }

        }

    }

    public Game() {
        try {
            setSize(1920, 1180);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            locations = new JPanel(cardLayout);

            Nekto nekto = new Nekto();
            nekto.setFinishListener(this::handleNektoFinished);// реакция на  завершение локации handleNektoFinished--это finishlistener
            addLocation(nekto);

            Forest forest = new Forest();
            addLocation(forest);

            switchToLocation("Nekto");
            add(locations);
            setVisible(true);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении изображения4: " + e.getMessage());
        }
        addMouseListener(vl);
    }

}



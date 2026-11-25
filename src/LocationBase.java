import javax.swing.JPanel;

public abstract class LocationBase extends JPanel {
    protected final int SPEED = 5;
    protected LocationBase() {
        setFocusable(true);
    }

    //имя локации для CardLayout
    public abstract String getLocationId();
}


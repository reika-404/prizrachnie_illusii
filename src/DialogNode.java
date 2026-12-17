import java.awt.image.BufferedImage;

class DialogNode {
    String text;
    //BufferedImage image;
    DialogNode next;
    DialogNode choice1;
    DialogNode choice2;
    boolean has_choice;
    String flagToAdd;
    boolean finishesLocation;
    DialogNode(/*BufferedImage image*/ String text, boolean has_choice) {
        //this.image = image;
        this.text = text;
        this.has_choice = has_choice;
    }
    DialogNode(String text) {
        this(text, false);
    }
}

class DialogNode {
    String text;
    DialogNode choice1;
    DialogNode choice2;
    boolean has_choice;
    String flagToAdd;
    boolean finishesLocationChoice1;
    boolean finishesLocationChoice2;
    DialogNode(String text, boolean has_choice) {
        this.text = text;
        this.has_choice = has_choice;
    }
    DialogNode(String text) {
        this(text, false);
    }
}

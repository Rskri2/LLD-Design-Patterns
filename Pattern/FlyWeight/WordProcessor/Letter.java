package Pattern.FlyWeight.WordProcessor;

public class Letter implements DocumentCharacter {
    private final char character;
    private String font;
    private int fontSize;
    public Letter(char character, String font, int fontSize){
        this.character = character;
        this.font = font;
        this.fontSize = fontSize;
    }
    @Override
    public void display(int row, int column) {
        System.out.println(character);
    }
}

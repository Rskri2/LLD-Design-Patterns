package Pattern.FlyWeight.WordProcessor;

public class Main {
    public static void main(String[] args) {
        DocumentCharacter documentCharacter = CharacterFactory.getCharacter('A');
        documentCharacter.display(1, 2);
    }
}

package Pattern.FlyWeight.WordProcessor;

import java.util.HashMap;
import java.util.Map;

public class CharacterFactory {
    private static Map<Character, DocumentCharacter> charMap = new HashMap<>();
    public static DocumentCharacter getCharacter(char character){
        if(!charMap.containsKey(character)){
            DocumentCharacter character1 = new Letter(character,"Arial", 10);
            charMap.put(character, character1);
        }
        return charMap.get(character);
    }
}

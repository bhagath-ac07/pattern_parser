import java.util.*;
public class Main {
    public static void main(String[] args) {

        String str = " ";

        parseString(str);
    }

    public static void parseString(String str) {
        String[] split = str.split(" ");
        List<UnicodeCharacters> unicodeCharactersArr = new ArrayList<>();
        for(int i=0;i<split.length; i++) {
            unicodeCharactersArr.add(new UnicodeCharacters(Integer.parseInt(split[i]), Integer.parseInt(split[i+2]), Character.valueOf(split[i+1].charAt(0))));
            ++i;
            ++i;
        }


        Map<Integer,Map<Integer,Character>> integerMapMap = new TreeMap<>(Collections.reverseOrder());

        for(UnicodeCharacters unicodeCharacters: unicodeCharactersArr) {
            Map<Integer, Character> val = integerMapMap.getOrDefault(unicodeCharacters.y(), new TreeMap<>());
            val.put(unicodeCharacters.x(), unicodeCharacters.c());
            integerMapMap.put(unicodeCharacters.y(), val);
        }



        StringBuilder sb = new StringBuilder();
        integerMapMap.forEach((k, v) -> {
            int[] i = {0}; // Use an array to make `i` effectively final
            v.forEach((y, c) -> {
                while (i[0] < y) {
                    sb.append(" ");
                    i[0]++;
                }
                sb.append(c);
                i[0]++;
            });
            sb.append("\n");
        });
        System.out.println(sb.toString());
    }

}

record UnicodeCharacters(int x, int y, char c){}
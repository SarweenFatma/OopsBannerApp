import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    public static Map<Character, String[]> createCharacterPatterns() {
        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        map.put('P', new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        });

        map.put('S', new String[]{
                " ***** ",
                "*     *",
                "*      ",
                " ***** ",
                "      *",
                "*     *",
                " ***** "
        });

        map.put(' ', new String[]{
                "  ",
                "  ",
                "  ",
                "  ",
                "  ",
                "  ",
                "  "
        });

        return map;
    }

    public static void printBanner(String message, Map<Character, String[]> patterns) {
        StringBuilder[] lines = new StringBuilder[7];

        for (int i = 0; i < 7; i++) {
            lines[i] = new StringBuilder();
        }

        for (char c : message.toCharArray()) {
            String[] pattern = patterns.get(c);
            for (int i = 0; i < 7; i++) {
                lines[i].append(pattern[i]).append("  ");
            }
        }

        for (int i = 0; i < 7; i++) {
            System.out.println(lines[i]);
        }
    }

    public static void main(String[] args) {
        Map<Character, String[]> patterns = createCharacterPatterns();
        printBanner("OOPS", patterns);
    }
}
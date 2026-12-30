package ar.edu.itba.eda.strings;

public class Soundex {
    private String encoding;

    public Soundex(String palabra) {
        this.encoding = representation(palabra);
    }

    private static char getMapping(char c) {
        switch (c) {
            case 'B': case 'F': case 'P': case 'V':
                return '1';
            case 'C': case 'G': case 'J': case 'K': case 'Q': case 'S': case 'X': case 'Z':
                return '2';
            case 'D': case 'T':
                return '3';
            case 'L':
                return '4';
            case 'M': case 'N':
                return '5';
            case 'R':
                return '6';
            default:
                return '0'; // vocales, H, W, Y
        }
    }

    public static String representation(String s){
        s = s.toUpperCase();
        char[] IN = s.toCharArray();
        char[] OUT = {'0','0','0','0'};
        OUT[0] = IN[0];
        int count = 1;
        char current, last = getMapping(IN[0]);
        for (int i = 1; i < IN.length && count < 4; i++){
            char iter = IN[i];
            current = getMapping(iter);
            if(current != '0' && current != last){
                OUT[count++] = current;
            }
            last = current;
        }
        return  new String(OUT);
    }

    @Override
    public String toString() {
        return encoding;
    }
}

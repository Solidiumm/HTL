
/**
 *String s = "abcdeefnv"  
 * ee nicht moeglich aber ist das das langstae in ganze Zeichenkette
 *
 *Gesucht: Leangster Teilstring, der keine gleichen aufeinanderfolgenden Buchstaben 
 *enthaelt
 */
public class Zeichenkette
{

    private String strRandom;

    public Zeichenkette()
    {
        this.strRandom = "abcdutrnhfkthigjtlvjdbkgeefghijklmnopq";
    }

    public String langeStringOhneDopelBuchstabeFinden() {
        char[] arrayChar = this.strRandom.toCharArray();
        String str = "";
        String strGewhaelt = "";
        for (int i = 0 ; i < this.strRandom.length(); i++) {
            if (i < this.strRandom.length()-1 ) {
                if (arrayChar[i] != arrayChar[i+1]) {
                    str += arrayChar[i];
                } else {
                    str += arrayChar[i];
                    strGewhaelt = str;
                    str = "";
                }
            }else {
                str+= arrayChar[i];
            }
            if (str.length() > strGewhaelt.length()) {
                strGewhaelt = str;
            }
        }
        return strGewhaelt;
    }
}
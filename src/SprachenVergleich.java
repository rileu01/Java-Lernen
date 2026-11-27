import java.util.ArrayList; // Wird fuer dynamische Listen in Java benoetigt

public class SprachenVergleich {

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("   DER GROSSE VERGLEICH: PYTHON 3  vs.  C++  vs.  JAVA 25        ");
        System.out.println("=================================================================\n");

        // -----------------------------------------------------------------
        // 1. VARIABLEN & KONSTANTEN
        // -----------------------------------------------------------------
        System.out.println("--- 1. VARIABLEN & KONSTANTEN ---");
        System.out.println("[Python 3] : alter = 35 | temp = 21.5 | aktiv = True  | PI = 3.14 (Konvention)");
        System.out.println("[C++]      : int alter = 35; | double temp = 21.5; | bool aktiv = true; | const double PI = 3.14;");

        // Echter Java-Code:
        int alter = 35;
        double temp = 21.5;
        char buchstabe = 'J';        // Einzelnes Zeichen: einfache Anfuehrungszeichen ''
        boolean aktiv = true;        // Kleingeschrieben wie in C++, nicht 'True' wie in Python
        final double PI = 3.14;      // 'final' macht die Variable unveraenderlich

        System.out.println("[Java Run] : alter=" + alter + ", temp=" + temp + ", char=" + buchstabe + ", aktiv=" + aktiv + ", PI=" + PI + "\n");


        // -----------------------------------------------------------------
        // 2. STRINGS & TEXT-FORMATIERUNG
        // -----------------------------------------------------------------
        System.out.println("--- 2. STRINGS & TEXT-FORMATIERUNG ---");
        System.out.println("[Python 3] : name = \"Frank\"  ->  print(f\"Hallo {name}, Version {alter}\")");
        System.out.println("[C++]      : std::string name = \"Frank\";  ->  std::cout << \"Hallo \" << name;");

        // Echter Java-Code:
        String name = "Frank";       // String immer mit grossem 'S' und doppelten Anfuehrungszeichen ""
        String begruessung = String.format("Hallo %s, du bist %d Jahre alt.", name, alter);

        System.out.println("[Java Run] : " + begruessung + "\n");


        // -----------------------------------------------------------------
        // 3. LOGISCHE OPERATOREN (UND, ODER, NICHT)
        // -----------------------------------------------------------------
        System.out.println("--- 3. LOGISCHE OPERATOREN (AND / OR / NOT) ---");
        System.out.println("[Python 3] : if alter >= 18 and aktiv and not False:");
        System.out.println("[C++]      : if (alter >= 18 && aktiv && !false) { ... }");

        // Echter Java-Code (identisch zu C++):
        boolean zugangErlaubt = (alter >= 18) && aktiv && !false;

        System.out.println("[Java Run] : Zugang erlaubt = " + zugangErlaubt + "\n");


        // -----------------------------------------------------------------
        // 4. STRING-VERGLEICHE (DIE WICHTIGSTE JAVA-FALLE!)
        // -----------------------------------------------------------------
        System.out.println("--- 4. STRING-VERGLEICHE (== vs. .equals) ---");
        System.out.println("[Python 3] : text1 == text2      -> True  (prueft Inhalt)");
        System.out.println("[C++]      : text1 == text2      -> true  (prueft Inhalt bei std::string)");

        // Echter Java-Code:
        String text1 = "Ubuntu";
        String text2 = new String("Ubuntu"); // Erzwingt neues Objekt im Speicher

        System.out.println("[Java Run] : text1 == text2      -> " + (text1 == text2) + " (FALSCH! Prueft nur Speicheradresse)");
        System.out.println("[Java Run] : text1.equals(text2) -> " + text1.equals(text2) + "  (RICHTIG! Prueft echten Textinhalt)\n");


        // -----------------------------------------------------------------
        // 5. BEDINGUNGEN (IF / ELIF / ELSE)
        // -----------------------------------------------------------------
        System.out.println("--- 5. BEDINGUNGEN (IF / ELSE IF / ELSE) ---");
        System.out.println("[Python 3] : if temp > 25: ... elif temp >= 15: ... else: ...");
        System.out.println("[C++]      : if (temp > 25) { ... } else if (temp >= 15) { ... } else { ... }");

        // Echter Java-Code (wie C++, 'elif' gibt es nicht, es heisst 'else if'):
        String wetter;
        if (temp > 25) {
            wetter = "Warm";
        } else if (temp >= 15) {
            wetter = "Angenehm";
        } else {
            wetter = "Kuehl";
        }
        System.out.println("[Java Run] : Bei " + temp + " Grad ist es: " + wetter + "\n");


        // -----------------------------------------------------------------
        // 6. SCHLEIFEN (FOR-SCHLEIFE)
        // -----------------------------------------------------------------
        System.out.println("--- 6. ZAEHLSCHLEIFE (FOR) ---");
        System.out.println("[Python 3] : for i in range(1, 4): print(i)");
        System.out.println("[C++]      : for (int i = 1; i <= 3; i++) { std::cout << i; }");

        // Echter Java-Code:
        System.out.print("[Java Run] : ");
        for (int i = 1; i <= 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");


        // -----------------------------------------------------------------
        // 7. DYNAMISCHE LISTEN (list vs. vector vs. ArrayList)
        // -----------------------------------------------------------------
        System.out.println("--- 7. DYNAMISCHE LISTEN ---");
        System.out.println("[Python 3] : sprachen = [\"Python\", \"C++\"]  ->  sprachen.append(\"Java\")");
        System.out.println("[C++]      : std::vector<std::string> sprachen = {\"Python\", \"C++\"};  ->  sprachen.push_back(\"Java\");");

        // Echter Java-Code (Beachte: In <> duerfen keine primitiven Typen wie 'int' stehen, sondern 'Integer'):
        ArrayList<String> sprachen = new ArrayList<>();
        sprachen.add("Python");
        sprachen.add("C++");
        sprachen.add("Java");

        System.out.println("[Java Run] : Liste = " + sprachen + " | Anzahl Elemente = " + sprachen.size());
    }
}

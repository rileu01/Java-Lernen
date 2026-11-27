public class CppVsJava {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("   VERGLEICH: VARIABLEN & OPERATOREN (C++ vs. JAVA) ");
        System.out.println("====================================================\n");

        // ------------------------------------------------------------
        // 1. PRIMITIVE DATENTYPEN (Zahlen, Zeichen, Wahrheitswerte)
        // ------------------------------------------------------------
        System.out.println("--- 1. PRIMITIVE DATENTYPEN ---");

        // Echter Java-Code:
        int alter = 35;
        double temperatur = 21.5;
        char buchstabe = 'J';         // Immer einfache Anführungszeichen!
        boolean istAktiv = true;      // In C++ heisst der Typ 'bool'
        final double PI = 3.14159;    // In C++ heisst das Schluesselwort 'const'

        // C++-Gegenstueck als Konsolen-Ausgabe:
        System.out.println("[C++ Code] :");
        System.out.println("  int alter = 35;");
        System.out.println("  double temperatur = 21.5;");
        System.out.println("  char buchstabe = 'J';");
        System.out.println("  bool istAktiv = true;");
        System.out.println("  const double PI = 3.14159;\n");

        // Echte Java-Ausgabe:
        System.out.println("[Java Laufzeit-Werte] :");
        System.out.println("  alter=" + alter + ", temp=" + temperatur + ", char=" + buchstabe + ", aktiv=" + istAktiv + ", PI=" + PI);
        System.out.println();


        // ------------------------------------------------------------
        // 2. STRINGS (Zeichenketten)
        // ------------------------------------------------------------
        System.out.println("--- 2. STRINGS (ZEICHENKETTEN) ---");

        // Echter Java-Code (String wird gross geschrieben, kein #include noetig):
        String sprache = "Java";      // Immer doppelte Anfuehrungszeichen!

        System.out.println("[C++ Code] :");
        System.out.println("  #include <string>");
        System.out.println("  std::string sprache = \"C++\";\n");

        System.out.println("[Java Laufzeit-Wert] :");
        System.out.println("  sprache = " + sprache);
        System.out.println();


        // ------------------------------------------------------------
        // 3. VERGLEICHE BEI ZAHLEN (Identisch in C++ und Java)
        // ------------------------------------------------------------
        System.out.println("--- 3. VERGLEICHE BEI ZAHLEN (==, !=, <, >, <=, >=) ---");

        int a = 10;
        int b = 20;

        System.out.println("[C++ Code] : if (a < b && a != b) { ... }");
        System.out.println("[Java Ergebnis fuer a=10, b=20] :");
        System.out.println("  a == b : " + (a == b));
        System.out.println("  a != b : " + (a != b));
        System.out.println("  a < b  : " + (a < b));
        System.out.println("  a >= 10: " + (a >= 10));
        System.out.println();


        // ------------------------------------------------------------
        // 4. ACHTUNG FALLE: STRING-VERGLEICHE!
        // ------------------------------------------------------------
        System.out.println("--- 4. WICHTIGSTER UNTERSCHIED: STRING-VERGLEICHE ---");

        String text1 = "Hallo";
        String text2 = new String("Hallo"); // Erzwingt neues Objekt im Speicher

        System.out.println("[C++ Code] :");
        System.out.println("  if (text1 == text2)      // PRUEFT INHALT -> true in C++!");
        System.out.println("  if (text1 != text2)      // PRUEFT UNGLEICHHEIT\n");

        System.out.println("[Java Code & Ergebnis] :");
        // FALSCH in Java: '==' prueft nur die Speicheradresse (wie Pointer in C++)!
        System.out.println("  text1 == text2       -> " + (text1 == text2) + "  <-- FALSCH! Prueft nur Speicheradresse!");
        
        // RICHTIG in Java: '.equals()' prueft den echten Textinhalt!
        System.out.println("  text1.equals(text2)  -> " + text1.equals(text2) + "   <-- RICHTIG! Prueft den Inhalt!");
        
        // Ungleichheit bei Strings in Java mit '!' davor:
        System.out.println("  !text1.equals(text2) -> " + (!text1.equals(text2)) + "  <-- RICHTIG fuer Ungleichheit (!=)");
    }
}

import java.util.Scanner;

public class Startquiz {
    /**
     * Klassen Startquiz ansvarar för att starta glosförhöret.
     * Den visar frågor, tar emot användarens svar och räknar resultatet.
     */
    // Metod som kör hela quizet
    public static void startQuiz() {
        quiz quizstart = new quiz();

        System.out.println("** GLOSÖVNING ENGELSKA");

        int korrekt = 0;
        int totalt = 0;
        for (Word w : quizstart.wordList()) {
            System.out.println(w.getSwedish() + " : ");
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase(w.getEnglish())) {
                korrekt++;
                totalt++;
                System.out.println("korrekt! " + korrekt + " av " + totalt + " ord");
            } else {
                totalt++;
                System.out.println("Du svarade på totalt " + totalt + " och hade " + korrekt + " rätt. välkommen åter!");
               scanner.nextLine();
            }
        }
    }
}
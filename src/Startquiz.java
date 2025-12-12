import java.util.Scanner;

public class Startquiz {

    public static void startQuiz() {
        quiz quizstart = new quiz();

        System.out.println(quizstart.wordList());

        System.out.println("** GLOSÖVNING ENGELSKA");

        int korrekt = 0;
        int totalt = 0;
        for (Word w : quizstart.wordList()) {
            System.out.println(w.getSwedish() + " : ");
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase(w.getEnglish())) {
                System.out.println("Rätt");
                korrekt++;
                totalt++;
            } else {
                totalt++;
                System.out.println("Fel! Rätt svar är: " + w.getEnglish());
                break;
            }
        }
        System.out.println("antal word var" + korrekt);
        System.out.println("antala korrekta svar var" + korrekt);
    }
}
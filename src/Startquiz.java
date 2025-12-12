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
                System.out.println("korrekt " + korrekt " av " + totalt " ord");
            } else {
                System.out.println("Du svarade på totalt" + totalt +" och hade " + korrekt " rätt"):
               scanner.nextLine();
            }
        }
    }
}
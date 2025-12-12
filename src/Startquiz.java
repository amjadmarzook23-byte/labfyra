import java.util.Scanner;

public class Startquiz {

    public static boolean startQuiz() {
        quiz quizstart = new quiz();

        System.out.println(quizstart.wordList());

        System.out.println("** GLOSÖVNING ENGELSKA");

        int korrekt = 0;
        int totalt = 0;
for (Word w : quizstart.wordList()) {
    Scanner scanner = new Scanner(System.in);
    System.out.println(w.getSwedish());
    if (scanner.equals(w.getEnglish())) {
        korrekt++;
        totalt++;
        else {

        }
    }

}

        return true;
    }


}

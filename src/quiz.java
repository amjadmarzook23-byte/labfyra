import java.util.ArrayList;

public class quiz {
    // ArrayList som lagrar alla glosor
    private final ArrayList<Word> word = new ArrayList<>();
    // Konstruktor som körs när quiz-objekt skapas
    public quiz() {
        createWords();
    }
    /**
     * Klassen quiz skapar och lagrar en lista med glosor.
     * Varje glosa består av ett Word-objekt.
     */

    private void createWords() {
        word.add(new Word("hund", "dog"));
        word.add(new Word("stol", "chair"));
        word.add(new Word("vatten", "water"));
        word.add(new Word("himmel", "sky"));
        word.add(new Word("fönster", "window"));
        word.add(new Word("bok", "book"));
        word.add(new Word("skog", "forest"));
        word.add(new Word("sol", "sun"));
        word.add(new Word("nyckel", "key"));
        word.add(new Word("äpple", "apple"));


    }
    // Metod som returnerar hela listan med glosor
    public ArrayList<Word>wordList()
    {
        return word;
    }
    }



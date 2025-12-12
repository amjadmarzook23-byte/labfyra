import java.util.ArrayList;

public class quiz {
    private final ArrayList<Word> word = new ArrayList<>();
    public quiz() {
        createWords();
    }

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

    public ArrayList<Word>wordList()
    {
        return word;
    }
    }



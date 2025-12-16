public class Word {
    private final String swedish;
    private final String english;
    /**
     * Klassen quiz skapar och lagrar en lista med glosor.
     * Varje glosa består av ett Word-objekt.
     */

    public Word(String swedish, String english)
    {
        this.swedish = swedish;
        this.english = english;
    }


    public String getSwedish()
    {
        return  swedish;
    }

    public String getEnglish()
    {
        return  english;
    }

    }





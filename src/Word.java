public class Word {
    private final String swedish;
    private final String english;
    /**
     * Klassen Word representerar ett glosord.
     * Den innehåller ett svenskt ord och dess engelska översättning.
     */


    // Konstruktorn som skapar ett Word-objekt
    // Tar emot ett svenskt och ett engelskt ord
    public Word(String swedish, String english)
    {
        this.swedish = swedish;
        this.english = english;
    }

// returnerar den svenska ordet
    public String getSwedish()
    {
        return  swedish;
    }
// returnerar den engelska ordet
    public String getEnglish()
    {
        return  english;
    }

    }





public class Word {
    private final String swedish;
    private final String english;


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

    @Override
    public String toString()
    {
        return this.swedish + "svar: " + this.english;
    }
    }


public class Word {
    private String swedish;
    private String english;


    public Word(String word, String translation)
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


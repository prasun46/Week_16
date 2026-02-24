package week16;


/**
 * Write a description of class Q2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q2
{
    public static void main( String[] args)
    {
        
        String text=" aaaahhh Programming ";
        String trimmedText= text.trim();
        System.out.println(trimmedText);
        
        String firstTenChar= trimmedText.substring(0,10);
        System.out.println(firstTenChar);
        
        String[] words=trimmedText.split("\\s+");
        
        for(String word: words)
        {
            System.out.println(word);
        }
    }
}
package week16;


/**
 * Write a description of class Q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q5
{
    public static void main(String[] args)
    {
        String name=" Islington is College. College is Islington. ";
        String[] names= name.split("\\s+");
        String first= names[0];
        StringBuilder sb= new StringBuilder();
        sb.append(first).append(names[1]).append("977@#$");
        
        System.out.println(sb.toString());
        
    }
}
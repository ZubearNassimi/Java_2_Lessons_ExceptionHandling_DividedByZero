/**
 * @author Zubear Nassimi
 */
package ExceptionHandling;

public class DividedByZero 
{
    public static void main(String[]args)
    {
        //catching exceptions using conditions
        int den = 0;
        
        if(den !=0)
        {
            System.out.println("" + 4 / den);
        }
        System.out.println("Everything is okay");
        
        //or
        
        if(den == 0)
        {
            System.out.println("a 0 is not allowed");
        }
        else
        {
            System.out.println("" + 4 / den);
        }
        System.out.println("Everything is okay");
    }
}

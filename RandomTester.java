import java.util.Random;
/**
 * Write a description of class RandomTester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RandomTester
{
     // instance variables - replace the example below with your own
    private Random generator;
    private Random rand;
    

    /**
     * Constructor for objects of class RandomTester
     */
    public RandomTester()
    {
        generator = new Random();
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void printOneRandom()
    {
        // put your code here
        System.out.println("New Random number = " + generator.nextInt(10000)  );
    }
    /**
     * 
     */
    public void printMultiRandom(int howMany){
        int i = 0;
        while(i<howMany){
            System.out.println("This is your New Random number" + rand.nextInt(100));
            i++;
        }
        
        
    }
    public int throwDice()
    {
        int number = (rand.nextInt(6)+1);
        System.out.println("This is your new random dice number" + number);
        return number;
    }
}
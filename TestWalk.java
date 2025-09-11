// ***********************************************************
// TestWalk.java
//
// Program to test methods in the RandomWalk class.
// ***********************************************************
import java.util.RandomAccess;
import java.util.Scanner;
public class TestWalk{
public static void main (String[] args){
    // int maxSteps; // maximum number of steps in a walk
    // int maxCoord; // the maximum x and y coordinate
    // int x, y; // starting x and y coordinates for a walk
    // Scanner scan = new Scanner(System.in);
    // System.out.println ("\nRandom Walk Test Program");
    // System.out.println ();
    // System.out.print ("Enter the boundary for the square: ");
    // maxCoord = scan.nextInt();
    // System.out.print ("Enter the maximum number of steps: ");
    // maxSteps = scan.nextInt();
    // System.out.print ("Enter the starting x and y coordinates with " +
    // "a space between: ");
    // x = scan.nextInt();
    // y = scan.nextInt();

    // //MY CODE
    // RandomWalk walk1 = new RandomWalk(10, 5);
    // RandomWalk walk2 = new RandomWalk(maxCoord, maxSteps, x, y);
    // System.out.println(walk1);
    // System.out.println(walk2);

    // for (int i = 0; i < 5; i++){
    //     walk1.takeStep();
    //     walk2.takeStep();
    //     System.out.println(walk1);
    //     System.out.println(walk2);
    // }
    
    RandomWalk walker = new RandomWalk(20, 10);
    walker.walk();
    System.out.println(walker);
    System.out.println("Max Distance: "+walker.getMaxDistance());

    DrunkenWalk.simulateDrunks(20, 10, 100);

    Collisions.simulateParticles();
    }
}
import java.util.Random;

public class Collisions {
    public static void simulateParticles(){
        int timesColloied = 0;
        RandomWalk particle1 = new RandomWalk(100000, 2000000, -3, 0);
        RandomWalk particle2 = new RandomWalk(100000, 2000000, 3, 0);
        while (particle1.getstepsTaken() < 100000){
            if (samePosition(particle1, particle2)){
                timesColloied += 1;
            }
            particle1.takeStep();
            particle2.takeStep();
        }
        System.out.println("The particles collided: "+timesColloied+" times!");
    }

    public static boolean samePosition(RandomWalk p1, RandomWalk p2){
        return p1.getXCoord() == p2.getXCoord() && p1.getYCoord() == p2.getYCoord();
    }
}

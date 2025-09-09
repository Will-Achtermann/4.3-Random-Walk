public class DrunkenWalk {
    public static void simulateDrunks(int max, int edge, int numSim){
        int numFallen = 0;
        for (int i = 0; i < numSim;i++){
            RandomWalk walker1 = new RandomWalk(max, edge);
            walker1.walk();
            if (Math.abs(walker1.getXCoord()) == edge || Math.abs(walker1.getYCoord()) == edge){
                numFallen += 1;
            }
        }
        System.out.println(numFallen + " drunks fell out of "+numSim+" drunks.");
    }
}
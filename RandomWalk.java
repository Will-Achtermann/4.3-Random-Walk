import java.util.Random;

public class RandomWalk {
    private int xCoord;
    private int yCoord;
    private int maxSteps;
    private int stepsTaken;
    private int boundry;
    private int maxDistance;
    Random random = new Random();
    public RandomWalk(int max, int edge){
        this.maxSteps = max;
        this.boundry = edge;
        this.xCoord = this.yCoord = this.stepsTaken = this.maxDistance = 0;
    }
    public RandomWalk(int max, int edge, int xCoord, int yCoord){
        this.maxSteps = max;
        this.boundry = edge;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.maxDistance = 0;
    }
    public String toString(){
        return "Steps: "+stepsTaken+"; Position: ("+this.xCoord+","+this.yCoord+")";
    }
    //Getters
    public int getXCoord(){
        return this.xCoord;
    }
    public int getYCoord(){
        return this.yCoord;
    }
    public int getstepsTaken(){
        return this.stepsTaken;
    }
    public int getMaxDistance(){
        return this.maxDistance;
    }
    
    public void takeStep(){
        switch (random.nextInt(3)){
            case 0:
            //Up
                this.yCoord += 1;
                break;
            case 1:
                //Right
                this.xCoord += 1;
                break;
            case 2:
                //Down
                this.yCoord -= 1;
                break;
            case 3:
                //Left
                this.xCoord -= 1;
                break;
        }
        this.stepsTaken += 1;
    }
    public boolean moreSteps(){
        return this.stepsTaken < this.maxSteps;
    }
    public boolean inBounds(){
        return Math.abs(this.xCoord) < Math.abs(this.boundry) && Math.abs(this.yCoord) < Math.abs(this.boundry);
    }
    private int max(int num1, int num2){
        if (num1 > num2){
            return num1;
        }else{
            return num2;
        }
    }
    public void walk(){
        while (inBounds() == true && moreSteps() == true){
            takeStep();
            maxDistance = Math.abs(max(this.xCoord, this.yCoord));
        }
    }
    
    
}

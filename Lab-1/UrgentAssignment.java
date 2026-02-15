public class UrgentAssignment {
    private int effort;
    private int resources;
    private int difficulty;
    private double estScore; 

    private void calcScore(){
        this.estScore = 0.1 * effort * difficulty + Math.pow((resources * effort), 2)/ Math.PI * Math.sqrt(difficulty);
    }

    public UrgentAssignment(int effort, int resources, int difficulty) {
        this.effort = effort;
        this.resources = resources;
        this.difficulty = difficulty;
        calcScore();
    }

    public int getEffort(){
        return effort;
    }

    public int getNumResources(){
        return resources;
    }

    public int getDifficulty(){
        return difficulty;
    }

    public double getScore(){
        return estScore;
    }
}

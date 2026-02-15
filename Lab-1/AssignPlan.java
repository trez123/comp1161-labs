public class AssignPlan {
    private int numAssignments;
    private int numComplete;
    private double totalPoints;
    private int hoursAvailable;
    private String highestPriorityItem;

    public int getNumAssignments(){
        return numAssignments;
    }

    public int getNumComplete(){
        return numComplete;
    }

    public double getTotalPoints(){
        return totalPoints;
    }
    public int getHoursAvailable(){
        return hoursAvailable;
    }
    public String getHighestPriorityItem(){
        return highestPriorityItem;
    }

      public void setPriorityTo(String name){
      highestPriorityItem = name;
  }

    public AssignPlan(int numAssignments, int numComplete, int totalPoints, String highestPriorityItem){
        this.numAssignments = numAssignments;
        this.numComplete = numComplete;
        this.totalPoints = totalPoints;
        this.highestPriorityItem = highestPriorityItem;
    }

    public void setHighestPriorityItem(String highestPriorityItem){
        this.highestPriorityItem = highestPriorityItem;
    }

    public void handleAssignment(int effort){
        hoursAvailable -= effort;
        numComplete++;
        totalPoints += 1;
    }

    public void handleUrgentAssignment(String assignmentName, int effort, int resources, int difficulty){
        this.highestPriorityItem = assignmentName;
        UrgentAssignment urgetAssignment = new UrgentAssignment(effort, resources, difficulty);
        numAssignments++;
        numComplete++;
        hoursAvailable -= effort;
        totalPoints += urgetAssignment.getScore();
    }

}


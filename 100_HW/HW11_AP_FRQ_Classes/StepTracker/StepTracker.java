public class StepTracker{
    int goalSteps;
    int totalSteps;
    int activeDays;
    int totalDays;
    
    public StepTracker(int a){
        goalSteps = a;
    }
    
    public int activeDays(){
        return activeDays;
    }
    
    public double averageSteps(){
        if(totalDays == 0){
            return 0.0;
        }
        return (double)totalSteps / totalDays;
    }
    
    public void addDailySteps(int a){
        totalSteps = totalSteps + a;
        totalDays++;
        if(a >= goalSteps){
            activeDays++;
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
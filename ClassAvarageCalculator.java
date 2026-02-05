public class ClassAvarageCalculator {
    
   
    public static double calculateClassAverage(double score1, double score2) {
        System.out.println("Calculating average of 2 scores: " + score1 + ", " + score2);
        return (score1 + score2) / 2.0;
    }
    
   

    public static double calculateClassAverage(double score1, double score2, double score3) {
        System.out.println("Calculating average of 3 scores: " + score1 + ", " + score2 + ", " + score3);
        return (score1 + score2 + score3) / 3.0;
    }
    
   


    public static double calculateClassAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            System.out.println("Error: No scores provided");
            return 0.0;
        }
        
        double sum = 0.0;
        for (double score : scores) {
            sum += score;
        }
        
        System.out.println("Calculating average of " + scores.length + " scores");
        return sum / scores.length;
    }
    

    public static void main(String[] args) {
       
        double avg1 = calculateClassAverage(80.5, 99.3);
        System.out.println("Average (2 scores): " + avg1);
        System.out.println();
        

        double avg2 = calculateClassAverage(72.9, 81.4, 97.2);
        System.out.println("Average (3 scores): " + avg2);
        System.out.println();
        
        
        double[] scoresArray = {70.5, 84.3, 88.7, 91.1, 84.6};
        double avg3 = calculateClassAverage(scoresArray);
        System.out.println("Average (array): " + avg3);
        System.out.println();
        
      
        double[] emptyArray = {};
        double avg4 = calculateClassAverage(emptyArray);
        System.out.println("Average (empty array): " + avg4);
    }
}



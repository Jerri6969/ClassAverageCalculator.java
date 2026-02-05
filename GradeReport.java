public class GradeReport {
    
    public static void executeGradeReport(double score) {
        
        if (!validateScore(score)) {
            System.out.println(" Invalid Score ");
            return; 
        }
        
        
        char letterGrade = calculateLetterGrade(score);
        
        
        displayPerformanceMessage(letterGrade);
    }
    
    
    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }
    
    
    public static char calculateLetterGrade(double score) {
        if (score >= 95) return 'A';
        else if (score >= 85) return 'B';
        else if (score >= 75) return 'C';
        else if (score >= 65) return 'D';
        else return 'F';
    }
    
    
    public static void displayPerformanceMessage(char grade) {
        System.out.println(" Your grade is " + grade + ".");
        switch (grade) {
            case 'A':
                System.out.println("Excellent performance! Outstanding work!");
                break;
            case 'B':
                System.out.println("Good performance! Keep up the great work!");
                break;
            case 'C':
                System.out.println("Satisfactory performance. Room for improvement.");
                break;
            case 'D':
                System.out.println("Needs improvement. Consider seeking help.");
                break;
            case 'F':
                System.out.println("Unsatisfactory performance. Immediate attention required.");
                break;
            default:
                System.out.println("Invalid grade provided.");
        
        }
     
    }

    public static void main(String[] args) {
        System.out.println("STARTING GRADE REPORT ");
        
        // Test with various scores
        System.out.println("Testing score 95:");
        executeGradeReport(95);
        
        System.out.println("\nTesting score 82:");
        executeGradeReport(82);
        
        System.out.println("\nTesting score 75:");
        executeGradeReport(75);
        
        System.out.println("\nTesting score 58:");
        executeGradeReport(58);
        
        System.out.println("\nTesting score 30:");
        executeGradeReport(30);
        
        System.out.println("\nTesting score -5:");
        executeGradeReport(-5);
        
        System.out.println("\nTesting score 105:");
        executeGradeReport(105);
    }

    
}


    

       
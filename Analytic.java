package project;

public class Analytic {
    
    public void showStats(Result[] results)
    {
        System.out.println("Total Results: " + results.length);
    }
    
    
    public void showStats(Result[] results, boolean detailed)
    {
        showStats(results);
        
        if (detailed && results.length > 0)
        {
            int sum = 0;
        
            for (int i = 0; i < results.length; i++) {
                sum += results[i].getTotal();
            }
            double avg = (double) sum / results.length;
            System.out.println("Average Marks: " + avg);
        }
    }
    
    public Result getTopStudent(Result[] results) 
    {
        if (results == null || results.length == 0) {
            return null;
        }
        
        Result topStudent = results[0];
    
        for (int i = 1; i < results.length; i++) {
            if (results[i].getTotal() > topStudent.getTotal()) {
                topStudent = results[i];
            }
        }
        return topStudent;
    }
}
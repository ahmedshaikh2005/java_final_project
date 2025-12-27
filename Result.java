package project;

public class Result {
    private Student student;
    private Course course;
    private int total;
    private String grade;
    private double gpa;
    
    public Result(Student student, Course course, int total) {
        this.student = student;
        this.course = course;
        this.total = total;
        calculateGradeAndGPA();
    }
    
    private void calculateGradeAndGPA()
    {
        if (total >= 80)
        {
            grade = "A+";
            gpa = 4.0;
        }
        else if (total >= 75)
        {
            grade = "A";
            gpa = 3.75;
        }
        else if (total >= 70)
        {
            grade = "A-";
            gpa = 3.5;
        } 
        else if (total >= 65) 
        {
            grade = "B+";
            gpa = 3.25;
        }
        else if (total >= 60)
        {
            grade = "B";
            gpa = 3.0;
        }
        else if (total >= 55) 
        {
            grade = "B-";
            gpa = 2.75;
        }
        else if (total >= 50)
        {
            grade = "C+";
            gpa = 2.5;
        }
        else if (total >= 45)
        {
            grade = "C";
            gpa = 2.25;
        }
        else if (total >= 40)
        {
            grade = "D";
            gpa = 2.0;
        }
        else 
        {
            grade = "F";
            gpa = 0.0;
        }
    }
    
    
    public Student getStudent() 
    {
    	return student; 
    	}
    public void setStudent(Student student) 
    {
    	this.student = student;
    	}
    
    public Course getCourse()
    {
    	return course; 
    	}
    public void setCourse(Course course)
    {
    	this.course = course;
    	}
    
    public int getTotal() 
    {
    	return total;
    	}
    public void setTotal(int total)
    { 
        this.total = total; 
        calculateGradeAndGPA();
    }
    
    public String getGrade() { 
    	return grade;
    	}
    public void setGrade(String grade) 
    {
    	this.grade = grade;
    	}
    
    public double getGpa()
    {
    	return gpa;
    	}
    public void setGpa(double gpa) 
    {
    	this.gpa = gpa;
    	}
    
    public void showResult() {
        System.out.println("Student: " + student.getName() + " (" + student.getRoll() + ") | " + "Course: " + course.getCode() + " | Marks: " + total +   " | Grade: " + grade + " | GPA: " + gpa);
    }
}
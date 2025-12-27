package project;

public class Student extends Person 
{
    private String roll;
    private String dept;
    
    public Student(String name, int age, String roll, String dept) 
    {
        super(name, age);
        this.roll = roll;
        this.dept = dept;
    }
    
    public String getRoll() 
    {
    	return roll;
    	}
    public String getDept()
    { 
    	return dept;
    	}
    
    
    public void showInfo() 
    {
        System.out.println(name + " | " + roll + " | " + dept + " | Age: " + age);
    }
}
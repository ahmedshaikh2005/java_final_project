package project;
import java.sql.*;

public class DBManager {
    private DBConnection db;
    public DBManager() 
    {
    	db = new DBConnection();
    	}
    
       public boolean addStudent(Student s) {
        String sql = "INSERT INTO Student VALUES (?, ?, ?, ?)";
        try (PreparedStatement p = db.getConnection().prepareStatement(sql)) {
            p.setString(1, s.getName());
            p.setString(2, s.getRoll());
            p.setInt(3, s.getAge());
            p.setString(4, s.getDept());
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Couldn't add student: " + e.getMessage());
            return false;
        }
    }
    
      public Student[] getStudents() {
        try {
              Statement stmt1 = db.getConnection().createStatement();
            ResultSet rs1 = stmt1.executeQuery("SELECT COUNT(*) FROM Student");
            
            if (rs1.next()) {
                int count = rs1.getInt(1);
                if (count == 0) return new Student[0];
                
                  Statement stmt2 = db.getConnection().createStatement();
                ResultSet rs2 = stmt2.executeQuery("SELECT * FROM Student");
                
                Student[] students = new Student[count];
                int i = 0;
                while (rs2.next()) {
                    students[i] = new Student(
                        rs2.getString("name"), 
                        rs2.getInt("age"),
                        rs2.getString("roll"), 
                        rs2.getString("dept")
                    );
                    i++;
                }
                
                stmt2.close();
                rs2.close();
                return students;
            }
            
            stmt1.close();
            rs1.close();
        } catch (SQLException e) {
            System.out.println("Couldn't get students: " + e.getMessage());
        }
        return new Student[0];
    }
    
      public boolean updateStudent(Student s) {
        String sql = "UPDATE Student SET name=?, age=?, dept=? WHERE roll=?";
        try (PreparedStatement p = db.getConnection().prepareStatement(sql)) {
            p.setString(1, s.getName());
            p.setInt(2, s.getAge());
            p.setString(3, s.getDept());
            p.setString(4, s.getRoll());
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Couldn't update student: " + e.getMessage());
            return false;
        }
    }
    
      public boolean deleteStudent(String roll) {
        try {
              PreparedStatement p1 = db.getConnection().prepareStatement("DELETE FROM Result WHERE roll=?");
            p1.setString(1, roll);
            p1.executeUpdate();
            p1.close();
            
              PreparedStatement p2 = db.getConnection().prepareStatement("DELETE FROM Student WHERE roll=?");
            p2.setString(1, roll);
            boolean success = p2.executeUpdate() > 0;
            p2.close();
            
            return success;
        } catch (SQLException e) {
            System.out.println("Couldn't delete student: " + e.getMessage());
            return false;
        }
    }
    
     public boolean addResult(Result r) {
        try {
              PreparedStatement p1 = db.getConnection().prepareStatement("SELECT roll FROM Student WHERE roll=?");
            p1.setString(1, r.getStudent().getRoll());
            ResultSet rs1 = p1.executeQuery();
            if (!rs1.next()) {
                System.out.println("Student not found!");
                return false;
            }
            p1.close();
            rs1.close();
            
              PreparedStatement p2 = db.getConnection().prepareStatement("SELECT code FROM Course WHERE code=?");
            p2.setString(1, r.getCourse().getCode());
            ResultSet rs2 = p2.executeQuery();
            if (!rs2.next()) {
                System.out.println("Course not found!");
                return false;
            }
            p2.close();
            rs2.close();
            
             PreparedStatement p3 = db.getConnection().prepareStatement("INSERT INTO Result VALUES (?, ?, ?, ?, ?)");
            p3.setString(1, r.getStudent().getRoll());
            p3.setString(2, r.getCourse().getCode());
            p3.setInt(3, r.getTotal());
            p3.setString(4, r.getGrade());
            p3.setDouble(5, r.getGpa());
            boolean success = p3.executeUpdate() > 0;
            p3.close();
            
            return success;
        } catch (SQLException e) {
            System.out.println("Couldn't add result: " + e.getMessage());
            return false;
        }
    }
    
    public Result[] getResults() {
        try {
              Statement stmt1 = db.getConnection().createStatement();
            ResultSet rs1 = stmt1.executeQuery("SELECT COUNT(*) FROM Result");
            
            if (rs1.next()) {
                int count = rs1.getInt(1);
                if (count == 0) return new Result[0];
                
               Statement stmt2 = db.getConnection().createStatement();
                ResultSet rs2 = stmt2.executeQuery("SELECT * FROM Result");
                
                Result[] results = new Result[count];
                int i = 0;
                while (rs2.next()) {
                    Student student = getStudentByRoll(rs2.getString("roll"));
                    Course course = getCourseByCode(rs2.getString("courseCode"));
                    Result result = new Result(student, course, rs2.getInt("total"));
                    result.setGrade(rs2.getString("grade"));
                    result.setGpa(rs2.getDouble("gpa"));
                    results[i] = result;
                    i++;
                }
                
                stmt2.close();
                rs2.close();
                return results;
            }
            
            stmt1.close();
            rs1.close();
        } catch (SQLException e) {
            System.out.println("Couldn't get results: " + e.getMessage());
        }
        return new Result[0];
    }
    
      public Student getStudentByRoll(String roll) {
        try (PreparedStatement p = db.getConnection().prepareStatement("SELECT * FROM Student WHERE roll=?")) {
            p.setString(1, roll);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getString("name"), 
                    rs.getInt("age"),
                    rs.getString("roll"), 
                    rs.getString("dept")
                );
            }
        } catch (SQLException e) {
            System.out.println("Couldn't find student: " + e.getMessage());
        }
        return null;
    }
    
      public Course getCourseByCode(String code) {
        try (PreparedStatement p = db.getConnection().prepareStatement("SELECT * FROM Course WHERE code=?")) {
            p.setString(1, code);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                return new Course(
                    rs.getString("code"), 
                    rs.getString("name"),
                    rs.getInt("credits")
                );
            }
        } catch (SQLException e) {
            System.out.println("Couldn't find course: " + e.getMessage());
        }
        return null;
    }
    
    public int countStudents() {
        try (Statement stmt = db.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Student"))
        {
            if (rs.next()) return rs.getInt(1);
        }
        catch (SQLException e) {
            System.out.println("Couldn't count students: " + e.getMessage());
        }
        return 0;
    }
    
       public int countResults() {
        try (Statement stmt = db.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Result"))
        {
            if (rs.next()) return rs.getInt(1);
        }
        catch (SQLException e) 
        {
            System.out.println("Couldn't count results: " + e.getMessage());
        }
        return 0;
    }
    
       public boolean isConnected()
       {
    	   return db.isConnected();
    	   }
    
       public void close() 
       {
    	   db.close();
    	   }
}
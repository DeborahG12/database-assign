import java.sql.*;

public class MarksDAO {

    public void addMark(int studentId,int courseId,float mark){

        try(Connection con=DBConnection.getConnection()){

            String sql="INSERT INTO marks(student_id,course_id,marks) VALUES(?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);
            ps.setFloat(3,mark);

            ps.executeUpdate();

            System.out.println("Mark added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void getStudentMarks(int studentId){

        try(Connection con=DBConnection.getConnection()){

            String sql="SELECT * FROM marks WHERE student_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,studentId);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                System.out.println(
                        "Student:"+rs.getInt("student_id")+
                                " Course:"+rs.getInt("course_id")+
                                " Mark:"+rs.getFloat("marks"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void updateMark(int studentId,int courseId,float mark){

        try(Connection con=DBConnection.getConnection()){

            String sql="UPDATE marks SET marks=? WHERE student_id=? AND course_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setFloat(1,mark);
            ps.setInt(2,studentId);
            ps.setInt(3,courseId);

            ps.executeUpdate();

            System.out.println("Mark updated");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteMark(int studentId,int courseId){

        try(Connection con=DBConnection.getConnection()){

            String sql="DELETE FROM marks WHERE student_id=? AND course_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);

            ps.executeUpdate();

            System.out.println("Mark deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

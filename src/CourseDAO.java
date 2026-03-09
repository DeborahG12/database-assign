import java.sql.*;

public class CourseDAO {

    public void addCourse(String name,String desc){

        try(Connection con=DBConnection.getConnection()){

            String sql="INSERT INTO courses(course_name,course_description) VALUES(?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,name);
            ps.setString(2,desc);

            ps.executeUpdate();

            System.out.println("Course added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void getCourses(){

        try(Connection con=DBConnection.getConnection()){

            String sql="SELECT * FROM courses";

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(sql);

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                                rs.getString("course_name")+" "+
                                rs.getString("course_description"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteCourse(int id){

        try(Connection con=DBConnection.getConnection()){

            String sql="DELETE FROM courses WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println("Course deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

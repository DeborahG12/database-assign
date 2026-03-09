import java.sql.*;

public class StudentDAO {

    public void addStudent(String first,String last,String email,String dob){

        try(Connection con = DBConnection.getConnection()){

            String sql="INSERT INTO students(first_name,last_name,email,date_of_birth) VALUES(?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,first);
            ps.setString(2,last);
            ps.setString(3,email);
            ps.setDate(4,Date.valueOf(dob));

            ps.executeUpdate();

            System.out.println("Student added");

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void getStudents(){

        try(Connection con=DBConnection.getConnection()){

            String sql="SELECT * FROM students";

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(sql);

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                                rs.getString("first_name")+" "+
                                rs.getString("last_name")+" "+
                                rs.getString("email")+" "+
                                rs.getDate("date_of_birth"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void updateStudent(int id,String email){

        try(Connection con=DBConnection.getConnection()){

            String sql="UPDATE students SET email=? WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,email);
            ps.setInt(2,id);

            ps.executeUpdate();

            System.out.println("Student updated");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id){

        try(Connection con=DBConnection.getConnection()){

            String sql="DELETE FROM students WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println("Student deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
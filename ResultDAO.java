import java.sql.Connection;
import java.sql.PreparedStatement;

public class ResultDAO{
    public static void saveResult(String name, int score, int wrong, double percentage, String grade){

        try{

            Connection con=DBConnection.getConnection();

            String sql= "INSERT INTO results(student_name, score, wrong_answers, percentage, grade) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, score);
            ps.setInt(3, wrong);
            ps.setDouble(4, percentage);
            ps.setString(5, grade);

            ps.executeUpdate();

            System.out.println("Result Saved Successfully");
            con.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
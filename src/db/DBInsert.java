package db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DBInsert {

    public static void insertCourse(int id,
                                    String name,
                                    int credits) {

        String sql =
                "INSERT INTO courses VALUES(?,?,?)";

        try(Connection con =
                    DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql))
        {
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setInt(3,credits);

            ps.executeUpdate();

            System.out.println(
                    "Course Saved To PostgreSQL!");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void insertStudent(int id,
                                     String name,
                                     int score) {

        String sql =
                "INSERT INTO students VALUES(?,?,?)";

        try(Connection con =
                    DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql))
        {
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setInt(3,score);

            ps.executeUpdate();

            System.out.println(
                    "Student Saved To PostgreSQL!");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
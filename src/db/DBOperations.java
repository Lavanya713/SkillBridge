package db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DBOperations {

    // UPDATE STUDENT
    public static void updateStudent(int id,
                                     String name,
                                     int score) {

        String sql =
                "UPDATE students SET student_name=?, score=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, score);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Updated Successfully!");
            else
                System.out.println("Student Not Found!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE STUDENT
    public static void deleteStudent(int id) {

        String sql =
                "DELETE FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Deleted Successfully!");
            else
                System.out.println("Student Not Found!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE COURSE
    public static void updateCourse(int id,
                                    String name,
                                    int credits) {

        String sql =
                "UPDATE courses SET course_name=?, credits=? WHERE course_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, credits);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Course Updated Successfully!");
            else
                System.out.println("Course Not Found!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE COURSE
    public static void deleteCourse(int id) {

        String sql =
                "DELETE FROM courses WHERE course_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Course Deleted Successfully!");
            else
                System.out.println("Course Not Found!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
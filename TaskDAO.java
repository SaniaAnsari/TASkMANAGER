
package TASKMANAGER;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TaskDAO {

    // ADD TASK
    public void addTask(task t) {   //(DataType object) 

        //   String query = "INSERT INTO table_name (column1, column2) VALUES (?, ?)";
        String query = "INSERT INTO tasks (title, priority, status) VALUES (?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

             //  ps.setString(1, object.value1);
            ps.setString(1, t.title);
            ps.setString(2, t.priority);
            ps.setString(3, t.status);

            ps.executeUpdate();

            System.out.println("Task Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // VIEW TASKS
    public ArrayList<task> getAllTasks() {

        //ArrayList<DataType> list = new ArrayList<>();
        ArrayList<task> taskList = new ArrayList<>();



        //String query = "SELECT * FROM table_name";
        String query = "SELECT * FROM tasks";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) { //read database record one by one

                //rs.getString("column_name");  database se value nikalne ke liye
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String priority = rs.getString("priority");
                String status = rs.getString("status");

                task t = new task(title, priority);

                t.id = id;
                t.status = status;

                taskList.add(t);//add object to arraylist
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return taskList;
    }

    // UPDATE TASK
    public void updateTask(int id, String title, String priority) {

        //String query = "UPDATE table_name SET column1=?, column2=? WHERE id=?";
        String query = "UPDATE tasks SET title = ?, priority = ? WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, title);
            ps.setString(2, priority);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task Updated Successfully!");
            } else {
                System.out.println("Task ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE TASK
    public void deleteTask(int id) {

        //String query = "DELETE FROM table_name WHERE id=?";
        String query = "DELETE FROM tasks WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task Deleted Successfully!");
            } else {
                System.out.println("Task ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // COMPLETE TASK
    public void completeTask(int id) {

        String query = "UPDATE tasks SET status = ? WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, "Completed");
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task Completed Successfully!");
            } else {
                System.out.println("Task ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

//Common pattern for database operations using JDBC in Java:
// public void methodName() {

//     String query = "...";

//     try (
//         Connection con = DBConnection.getConnection();
//         PreparedStatement ps = con.prepareStatement(query)
//     ) {

//         // Set values

//         ps.executeUpdate();

//     } catch (SQLException e) {

//         e.printStackTrace();

//     }
// }
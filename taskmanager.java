
package TASKMANAGER;

import java.util.ArrayList;
import java.util.Scanner;

public class taskmanager {

    Scanner input = new Scanner(System.in);

    TaskDAO dao = new TaskDAO();

    public void start() {

        int choice;

        do {

            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Complete Task");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    completeTask();
                    break;

                case 6:
                    System.out.println("Exiting Task Manager...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    // ADD TASK
    public void addTask() {

        System.out.print("Enter Task Title: ");
        String title = input.nextLine();

        System.out.print("Enter Priority(high/medium/low2): ");
        String priority = input.nextLine();

        task t = new task(title, priority);

        dao.addTask(t);
    }

    // VIEW TASKS
    public void viewTasks() {

        ArrayList<task> tasks = dao.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No Tasks Found!");
            return;
        }

        for (task t : tasks) {

            System.out.println("\nTask ID: " + t.id);
            System.out.println("Title: " + t.title);
            System.out.println("Priority: " + t.priority);
            System.out.println("Status: " + t.status);
        }
    }

    // UPDATE TASK
    public void updateTask() {

        System.out.print("Enter Task ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter New Title: ");
        String title = input.nextLine();

        System.out.print("Enter New Priority: ");
        String priority = input.nextLine();

        dao.updateTask(id, title, priority);
    }

    // DELETE TASK
    public void deleteTask() {

        System.out.print("Enter Task ID: ");
        int id = input.nextInt();
        input.nextLine();

        dao.deleteTask(id);
    }

    // COMPLETE TASK
    public void completeTask() {

        System.out.print("Enter Task ID: ");
        int id = input.nextInt();
        input.nextLine();

        dao.completeTask(id);
    }
}


package TASKMANAGER;

public class task {

    int id;
    String title;
    String priority;
    String status;

    public task(String title, String priority) {
        this.title = title;
        this.priority = priority;
        this.status = "Pending";
    }
}

import java.util.Scanner;

public class todolist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] tasks = new String[10];
        int count = 0;
        int choice;

        do {
            System.out.println("==== TO DO LIST ====");
            System.out.println("1. Add task:");
            System.out.println("2. Update task");
            System.out.println("3. Delete task");
            System.out.println("4. View Task");
            System.out.println("5. Exit Task");

            System.out.print("Enter task number:");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1:
                    System.out.print("Enter task :");
                    tasks[count] = sc.nextLine();
                    count++;
                    System.out.println("Task added successfully.");
                    break;  
            
                case 2:
                    System.out.print("Enter task number to update:");
                    int updateIndex = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new task:");
                    tasks[updateIndex - 1] = sc.nextLine();
                    System.out.println("Task updated successfully.");
                    break;  
                case 3:
                    System.out.print("Enter task number to delete:");
                    int deleteIndex = sc.nextInt();
                    sc.nextLine();
                    for (int i = deleteIndex - 1; i < count - 1; i++) {
                        tasks[i] = tasks[i + 1];
                    }
                    count--;
                    System.out.println("Task deleted successfully.");
                    break;
                case 4:
                    System.out.println("==== TASK LIST ====");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". " + tasks[i]);
                    }
                    break;
                case 5:
                    System.out.println("Exiting the program..."); 
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        } while (choice != 5);
    }
    
}

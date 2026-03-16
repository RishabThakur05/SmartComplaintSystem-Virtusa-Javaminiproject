import module.AdminModule;
import module.StudentModule;
import service.ComplaintService;
import util.InputHelper;

public class Main {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  SMART STUDENT COMPLAINT MANAGEMENT SYSTEM  ");
        System.out.println("==============================================");

        ComplaintService service = new ComplaintService();
        StudentModule studentModule = new StudentModule(service);
        AdminModule   adminModule   = new AdminModule(service);

        boolean running = true;
        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Student Login");
            System.out.println("2. Admin Login");
            System.out.println("0. Exit");

            int choice = InputHelper.readInt("Choose: ", 0, 2);
            switch (choice) {
                case 1 -> studentModule.menu();
                case 2 -> adminModule.menu();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
            }
        }
    }
}

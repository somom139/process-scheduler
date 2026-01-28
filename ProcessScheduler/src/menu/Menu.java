package menu;

import dao.ProcessDAO;
import dao.ProcessDAOImpl;
import model.Process;
import java.util.Scanner;

public class Menu {
    private ProcessDAO dao = new ProcessDAOImpl();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- Process Scheduler ---");
            System.out.println("1. Add Process");
            System.out.println("2. View Processes");
            System.out.println("3. Run FCFS");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addProcess();
                case 2 -> dao.getAll();
                case 3 -> dao.runFCFS();
                case 4 -> System.exit(0);
            }
        }
    }

    private void addProcess() {
        System.out.print("PID: ");
        int pid = sc.nextInt();
        System.out.print("Burst Time: ");
        int bt = sc.nextInt();
        dao.add(new Process(pid, bt));
    }
}

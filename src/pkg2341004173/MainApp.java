package pkg2341004173;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) {
        System.out.println("Priyabrata_Dash - JDBC Library Loan System (Derby Embedded)");
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nMain Menu:\n1) Initialize schema\n2) Register member\n3) Add book\n4) Process loan\n5) Record return\n6) List active loans for member\n7) Run performance evaluation\n8) Shutdown database and exit\nSelect option:");
            String opt = scanner.nextLine().trim();
            try {
                switch (opt) {
                    case "1":
                        SchemaInitializer.initialize();
                        break;
                    case "2":
                        System.out.print("Enter member name: ");
                        String name = scanner.nextLine();
                        int memId = BusinessLogic.registerMember(name);
                        System.out.println("Member created. ID=" + memId);
                        break;
                    case "3":
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();
                        int bid = BusinessLogic.addBook(isbn, title);
                        System.out.println("Book added. ID=" + bid);
                        break;
                    case "4":
                        System.out.print("Enter Book ID: ");
                        int bookId = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Member ID: ");
                        int memberId = Integer.parseInt(scanner.nextLine());
                        BusinessLogic.processLoan(bookId, memberId);
                        break;
                    case "5":
                        System.out.print("Enter Loan ID: ");
                        int loanId = Integer.parseInt(scanner.nextLine());
                        BusinessLogic.returnBook(loanId);
                        break;
                    case "6":
                        System.out.print("Enter Member ID: ");
                        int m = Integer.parseInt(scanner.nextLine());
                        List<String> loans = BusinessLogic.queryActiveLoansByMember(m);
                        loans.forEach(System.out::println);
                        break;
                    case "7":
                        System.out.println("Executing performance evaluation (this may take some time)...");
                        PerformanceEvaluator.runAllAndReport();
                        break;
                    case "8":
                        System.out.println("Shutting down the database and exiting.");
                        ConnectionManager.shutdown();
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid selection.");
                }
            } catch (SQLException e) {
                System.err.println("SQL exception: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Unexpected error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}

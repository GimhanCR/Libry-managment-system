import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        LibryManagment manager = new LibryManagment();
        System.out.println("##### Welcome to Library Management System #####");
        System.out.println("press 1 for Adding books");
        System.out.println("press 2 for view books");
        System.out.println("press 3 for remove books");
        System.out.println("press 4 for exit");
        System.out.println("press 5 for search");
        System.out.println("Chose your option: ");
        int choise = scanner.nextInt();
        scanner.nextLine();
        switch (choise) {
            case 1:
                System.out.println("Enter book id: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                System.out.println("Enter book name: ");
                String name = scanner.nextLine();
                System.out.println("Enter book author: ");
                String author = scanner.nextLine();
                System.out.println("Enter book count: ");
                int count = scanner.nextInt();
                Book newbook = new Book(name, id, author, count );
                manager.add_Book(newbook);
                break;
            case 2:
                manager.displayAllInformation();
                break;
            case 3:
                System.out.println("Enter book id to remove: ");
                int removeid = scanner.nextInt();
                manager.removebook(removeid);
                break;
            case 4:
                System.out.println("Exiting system.....");
                scanner.close();

            case 5:
                System.out.println("Enter book id to search: ");
                int searchid = scanner.nextInt();
                manager.searchbook(searchid);
                break;
            default:
                System.out.println("Invalid choice try again!");
        }

    }

}
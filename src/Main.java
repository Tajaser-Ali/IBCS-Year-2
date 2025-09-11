import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompting user for input
        System.out.print("Enter the author's name as 'Last name, First name': ");
        String author = input.nextLine();  // Reads full input for author name

        System.out.print("Enter the year the book was published: ");
        int year = input.nextInt();  // Reads the year as integer
        input.nextLine(); // Consume the remaining newline character after nextInt()

        System.out.print("Enter the title of the book: ");
        String title = input.nextLine();  // Reads full line for the title

        System.out.print("Enter the publisher of the book: ");
        String publisher = input.nextLine();  // Reads full line for the publisher

        // Displaying the formatted citation
        System.out.println("\n" + author + ". " + title + ".");
        System.out.println(publisher + ", " + year + ".");
    }
}
// LibraryBookManagement.java
import java.util.*;
// Book class represents a single book in the library
class Book {
 String title;
 boolean issued;
 Book(String t) {
 title = t;
 issued = false;
 }
 public String toString() {
 return title + (issued ? " (Issued)" : " (Available)");
 }
}
public class LibraryBookManagement {
 // Queue for requests
 static Queue<Book> requestQueue = new LinkedList<>();
 // Stack for history (Undo support)
 static Stack<String> history = new Stack<>();
 // Catalog of books
 static List<Book> catalog = new ArrayList<>();
 static Scanner sc = new Scanner(System.in);
 public static void main(String[] args) {
 // Preload some books
 catalog.add(new Book("Algorithms"));
 catalog.add(new Book("Data Structures"));
 catalog.add(new Book("Operating Systems"));
 System.out.println("===== Library Book Management System =====");
 while (true) {
 menu();
 int c = getInt("Choice: ");
 switch (c) {
 case 1: showCatalog(); break;
 case 2: requestBook(); break;
 case 3: processRequest(); break;
 case 4: undoLast(); break;
 case 5: System.out.println("Exiting..."); return;
 default: System.out.println("Invalid option.");
 }
 }
 }
 // Show main menu
 static void menu() {
 System.out.println("\n1. Show Catalog");
 System.out.println("2. Request Borrow");
 System.out.println("3. Process Next Request");
 System.out.println("4. Undo Last Action");
 System.out.println("5. Exit");
 }
 // Display all books with status
 static void showCatalog() {
 System.out.println("\nCatalog:");
 for (int i = 0; i < catalog.size(); i++) {
 System.out.println((i + 1) + ". " + catalog.get(i));
 }
 }
 // Request to borrow a book
 static void requestBook() {
 showCatalog();
 int id = getInt("Enter book number to request: ") - 1;
 if (id < 0 || id >= catalog.size()) {
 System.out.println("Invalid book number.");
 return;
 }
 Book b = catalog.get(id);
 requestQueue.add(b);
 history.push("REQUEST:" + b.title);
 System.out.println("Requested: " + b.title);
 }
 // Process the next request in queue
 static void processRequest() {
 if (requestQueue.isEmpty()) {
 System.out.println("No requests to process.");
 return;
 }
 Book b = requestQueue.poll();
 b.issued = true;
 history.push("ISSUE:" + b.title);
 System.out.println("Issued: " + b.title);
 }
 // Undo last action
 static void undoLast() {
 if (history.isEmpty()) {
 System.out.println("Nothing to undo.");
 return;
 }
 String last = history.pop();
 if (last.startsWith("ISSUE:")) {
 String t = last.substring(6);
 for (Book b : catalog)
 if (b.title.equals(t)) {
 b.issued = false;
 System.out.println("Undid issue of " + t);
 return;
 }
 } else if (last.startsWith("REQUEST:")) {
 String t = last.substring(8);
 Iterator<Book> it = requestQueue.iterator();
 while (it.hasNext()) {
 if (it.next().title.equals(t)) {
 it.remove();
 System.out.println("Undid request of " + t);
 return;
 }
 }
 System.out.println("No matching request found to undo.");
 }
 }
 // Helper: get int input safely
 static int getInt(String msg) {
 System.out.print(msg);
 while (!sc.hasNextInt()) {
 sc.next();
 System.out.print("Enter a valid number: ");
 }
 int x = sc.nextInt();
 sc.nextLine();
 return x;
 }
}
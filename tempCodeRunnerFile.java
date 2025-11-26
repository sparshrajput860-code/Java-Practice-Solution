public class LibrarySystem {
    public static void main(String[] args) {
        LibraryManagementSystem book1 = new LibraryManagementSystem("The Alchemist", "Paulo Coelho");

        book1.borrowBook(); 
        book1.borrowBook();  
        book1.returnBook();  
        book1.returnBook();  
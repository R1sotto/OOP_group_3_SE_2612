public class LibraryBook(){
    private int bookID;
    private String title;
    private int availableCopies;
    private int totalCopies;
    private static int idGenerator = 1;
}

public LibraryBook(){
    bookId = idGenerator++;
    title = "Unknown";
    availableCopies = 0;
    totalCopies = 5;
}
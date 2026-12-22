public class LibraryBook {
    private int bookId;
    private String title;
    private int availableCopies;
    private int totalCopies;
    private static int idGenerator = 1;

    public LibraryBook() {
        bookId = idGenerator++;
        title = "Unknown";
        availableCopies = 0;
        totalCopies = 5;
    }

    public LibraryBook(String title, int availableCopies, int totalCopies) {
        this();
        setTitle(title);
        setTotalCopies(totalCopies);
        this.availableCopies = 0;
        if (availableCopies >= 0 && availableCopies <= this.totalCopies) {
            this.availableCopies = availableCopies;
        }
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // ... остальные методы внутри класса ...
}   // ← закрывающая скобка класса должна быть В КОНЦЕ файла
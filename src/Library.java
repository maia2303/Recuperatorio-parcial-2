public class Library {
    private String name;
    private LinkedList<Book> books;
    
    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>();
    }
    
    // Getters
    public String getName() { return name; }
    public LinkedList<Book> getBooks() { return books; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    
    public boolean addBook(Book bookAdd) {
        if (bookAdd != null) {
            this.books.addElement(bookAdd);
            System.out.println("Libro agregado.");
            return true;
        }
        return false;
    }
    
    public boolean removeBook(Book book) {
        Book bookRemove = findBookByIsbn(book.getIsbn());
        if (bookRemove != null) {
            this.books.removeElement(bookRemove);
            System.out.println("Libro eliminado.");
            return true;    
        }
        System.out.println("El libro no fue encontrado por ISBN.");
        return false;
    }
    
    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < this.books.getSize(); i++) {
            Book actualBook = this.books.getElement(i);
            if (actualBook.getIsbn().equals(isbn)) {
                return actualBook;
            }
        }
        return null;
    }
    
    public void findBookByDescription(String title) {
        for(int i = 0; i < this.books.getSize(); i++) { 
            Book actualBook = this.books.getElement(i);
            if(actualBook.getTitle().contains(title)) {
                System.out.println(actualBook.toString()); 
            }
        }
    }
    
    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> foundBooks = new LinkedList<>(); 
        if (title == null || title.isEmpty()) {
            return foundBooks; 
        }
        String searchTitle = title.toLowerCase();

        for (int i = 0; i < this.books.getSize(); i++) {
            Book actualBook = this.books.getElement(i);
            if (actualBook.getTitle().toLowerCase().contains(searchTitle)) {
                foundBooks.addElement(actualBook); 
            }
        }
        return foundBooks; 
    }

    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if(authorName == null || authorName.isEmpty()) {
            return foundBooks;
        }
        String searchAuthor = authorName.toLowerCase();
        for (int i = 0; i < this.books.getSize(); i++) {
            Book actualBook = this.books.getElement(i);
            if(actualBook.getAuthor().toLowerCase().contains(searchAuthor)) {
                foundBooks.addElement(actualBook);
            }
        }
        return foundBooks;
    }
    
    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> availableBooks = new LinkedList<>();
        for (int i = 0; i < this.books.getSize(); i++) {
            Book actualBook = this.books.getElement(i);
            if (actualBook.getAvailable()) {
                availableBooks.addElement(actualBook);
            }
        }
        return availableBooks;
    }
    
    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loanedBooks = new LinkedList<>();
        for (int i = 0; i < this.books.getSize(); i ++) {
            Book actualBook = this.books.getElement(i);
            if (!actualBook.getAvailable()) {
                loanedBooks.addElement(actualBook); 
            }
        }
        return loanedBooks;
    }

    public String getStatistics() {
        int totalBooks = this.books.getSize();
        int availableBooks = getAvailableBooks().getSize();
        int loanedBooks = getLoanedBooks().getSize();
        
        return String.format(
            "Estadísticas de la Biblioteca:\n" +
            "- Total de Libros: %d\n" +
            "- Libros Disponibles: %d\n" +
            "- Libros Prestados: %d\n",
            totalBooks, availableBooks, loanedBooks
        );
    }
    

    @Override
    public String toString() {
        return "Library Name: " + getName() + "\nTotal Books: " + this.books.getSize();
    }
}

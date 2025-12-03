public class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;
    private Pila<String> historial;
  
    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
        this.historial = new Pila<>();
    }

    //getters
    
    public String getTitle() {
        return title;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getPublicationYear() {
        return publicationYear;
    }
    
    public boolean getAvailable() {
        return available;
    }
    
    public int getTimesLoaned() {
        return timesLoaned;
    }
    
    //setters
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public void setTimesLoaned(int timesLoaned) {
        this.timesLoaned = timesLoaned;
    }
    

    public boolean lend() {
        if (available) {
            this.available = false;
            this.timesLoaned++;
            this.historial.push("Prestamo");
            return true;
        } 
        return false;
        
    }
    

    public boolean returnBook() {
        if(!available) {
            this.available = true;
            this.historial.push("Devolucion");
            return true;
        }
        return false;
    }
    
    public boolean deshacerUltOp() {
        if (this.historial.isEmpty()) {
            return false;
        }

        String ultimaAccion = this.historial.pop();
        if (ultimaAccion.equals("Prestamo")) {
            this.available = true;
            this.timesLoaned--;
            System.out.println("Deshaciendo prestamo");
            return true;
        } else if (ultimaAccion.equals("Devolucion")) {
            this.available = false;
            System.out.println("Deshaciendo devolucion");
            return true;
        }
        return false;
        
    }

    @Override
    public String toString() {
        return "---------------------- \n Book: \nTitle: " + getTitle() + "\nISBN: " + getIsbn() + "\n Author: " + getAuthor() + "\nPublication Year: " + getPublicationYear() + "\nAvailable: " + getAvailable() + "\nTimes Loaned: " + getTimesLoaned() + "\n----------------------";
    }
}

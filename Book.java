public class Book {
    private String isbn;
    private String title;
    private double price;
    private int pages;


    public Book(String isbn, String title, double price, int pages) {
        this.isbn = isbn;
        this.title = title;
        setPrice(price);
        setPages(pages);
    }


    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }


    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative.");
        }
    }

    public int getPages() {
        return pages;
    }


    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Pages must be greater than zero.");
        }
    }


    @Override
    public String toString() {
        return "Book [ISBN: " + isbn + ", Title: " + title + ", Price: " + price + ", Pages: " + pages + "]";
    }
}
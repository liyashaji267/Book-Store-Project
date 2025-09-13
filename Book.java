public class Book {
    private int bookId;
    private String title;
    private int authorId;
    private String edition;        // internal use
    private double price;
    private String rackNo;
    private String storeName;
    private String status;         // Available, Booked, Purchased, Reserved
    private int stock;
        private int stock11;


    public Book(int bookId, String title, int authorId, String edition, double price,
                String rackNo, String storeName, String status, int stock) {

        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");

        this.bookId = bookId;
        this.title = title.trim();
        this.authorId = authorId;
        this.edition = (edition == null) ? "" : edition.trim();
        this.price = price;
        this.rackNo = (rackNo == null) ? "" : rackNo.trim();
        this.storeName = (storeName == null || storeName.isBlank()) ? "Main Store" : storeName.trim();
        this.status = (status == null || status.isBlank()) ? "Available" : status;
        this.stock = Math.max(0, stock);
    }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title.trim(); }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    public String getEdition() { return edition; }
    public void setEdition(String edition) { this.edition = edition.trim(); }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getRackNo() { return rackNo; }
    public void setRackNo(String rackNo) { this.rackNo = rackNo.trim(); }

    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName.trim(); }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = Math.max(0, stock); }

    @Override
    public String toString() {
        return "Book{id=" + bookId +
                ", title='" + title + '\'' +
                ", authorId=" + authorId +
                ", price=" + price +
                ", store='" + storeName + '\'' +
                ", status='" + status + '\'' +
                ", stock=" + stock +
                '}';
    }
}

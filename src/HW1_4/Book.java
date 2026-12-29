package HW1_4;

public class Book {
    int id;
    int price;
    int page;
    String genre;
    String language;
    String title;

    public Book(int id, int price, int page, String genre, String language, String title) {
        this.id = id;
        this.price = price;
        this.page = page;
        this.genre = genre;
        this.language = language;
        this.title = title;
    }

    @Override
    public String toString() {
        return "HW1_4.Book{" +
                "id=" + id +
                ", price=" + price +
                ", page=" + page +
                ", genre='" + genre + '\'' +
                ", language='" + language + '\'' +
                ", title='" + title + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

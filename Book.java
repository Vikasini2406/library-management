class Book {
    private int id;
    private String name;
    private String author;
    private boolean available;

    public Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void display() {
        System.out.println(id + " | " + name + " | " + author + " | "
                + (available ? "Available" : "Borrowed"));
    }
}

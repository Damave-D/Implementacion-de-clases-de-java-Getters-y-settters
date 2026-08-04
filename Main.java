
    public static void main(String[] args) {


        Book book1 = new Book("978-0134677991", "100 años de soledad", 45.0, 400);
        Book book2 = new Book("978-0596897205", "Edipo ", 35.0, 120);


        System.out.println("--- BOOKS LIST ---");
        System.out.println(book1);
        System.out.println(book2);


        book1.setPrice(39.99);
        book2.setTitle("Edipo (Second Edition)");


        System.out.println("\n--- UPDATED DATA ---");
        System.out.println("Book 1 -> Title: " + book1.getTitle() + " | New Price: $" + book1.getPrice());
        System.out.println("Book 2 -> Title: " + book2.getTitle() + " | Total Pages: " + book2.getPages());
    }


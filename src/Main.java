public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Александр ", "Пушкин");
        Author author2 =  new Author("Константин", "Паустовский");

        Book book1 = new Book(author1, "Сказка о рыбаке и рыбке", 1833);
        Book book2 = new Book(author2, "Золотая роза",1955);


        System.out.println("author1.firstName = " + author1.firstName);
        System.out.println("author1.lastName = " + author1.lastName);

        System.out.println("author2.firstName = " + author2.firstName);
        System.out.println("author2.lastName = " + author2.lastName);


        System.out.println("Изменяем год публикации книги \"Золотая роза\"...");
        book2.setPublicYear(1956);
        System.out.println("author2.getPublicyear = " + book2.getPublicYear());

    }

}
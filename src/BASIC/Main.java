package BASIC;

public class Main {
   public static void main(String[] args)
   {
//       Student student1 = new Student("Aakash");
//       System.out.println("Name:"+student1.getName());
//       student1.add_Grade(8.34);
//       student1.add_Grade(8.2);
//       student1.add_Grade(8.1);
//       student1.add_Grade(7.719);
//       student1.add_Grade(7.727);
//       student1.add_Grade(8.04);
//       System.out.println("CGPA:"+student1.calculate_cgpa());
//       student1.display();
//       student1.remove_Grade(8.04);
//       System.out.println("CGPA:"+student1.calculate_cgpa());
//       Rectangle r1 = new Rectangle(1,2);
//       System.out.println("Area:"+r1.calculateArea());
//       System.out.println("Area:"+r1.calculatePerimeter());
//       r1.display();
       Library library = new Library();

       Book b1 = new Book(
               "101",
               "Java Programming",
               "James Gosling");

       Book b2 = new Book(
               "102",
               "Data Structures",
               "Mark Allen");

       library.addBook(b1);
       library.addBook(b2);

       Member member =
               new Member("M101", "Aakash");

       library.borrowBook("101", member);

       System.out.println();

       System.out.println(
               library.searchByTitle("Java"));

       System.out.println();

       library.returnBook("101", member);




   }

}

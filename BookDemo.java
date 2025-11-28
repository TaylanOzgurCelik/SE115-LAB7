public class BookDemo {

    /*In a separate class BookDemo;
1. create a Book object called b1.
2. Create another Book object called b2, that refers to the same object (b1). Then, call
addPages(20) using the second variable.
3. Print the data members’ information of both objects.
In comments, explain why both show the updated number of pages and how many objects are
actually created in memory?
As an extension, create a new Book object called b3 with the same values as the first object
(b1). Compare references of the two objects by printing objects (e.g.
System.out.println(b3). Compare field values of the two objects. In comments, explain why 
the reference comparison gives a different result than the field comparison*/ 
    public static void main(String[] args) {
        
        Book a= new Book("Başlık",100);

        Book b= a; // Not pass by value, this is linking reference
        // so there is actually just one object!

        b.increasePageCount(10);

        a.printBook(); // we see the change due to b being linked to reference

        Book c = new Book("HAH", 900);
        Book d = new Book("HAH", 900);
        if (c==d) { // this will not be true as the operation only compares the reference, not content
            System.out.println("THEY ARE THE SAME!!");
        }      
        if (c.page==d.page && c.title.equals(d.title)) { // notice how we used .equals too, this is relevant
            System.out.println("Their values are the same.");
        }
    }









}

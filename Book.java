public class Book {
    public int page;
    public String title;
    /*Scenario 3: Define a class Book with two data members: title and pages. Then, provide a
constructor to initialize these two fields to perform followings:
1. Write a method addPages that increases the number of pages.
2. Write a method printBook() that displays the title and page count.
In a separate class BookDemo;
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

    public Book(String title, int page){
        this.title=title;
        this.page=page;
    }
    public void increasePageCount(int amount){

        page+=amount;
    }
    public void printBook(){
        System.out.println("Title : "+title);
        System.out.println("Page Count : "+page);
    }

}

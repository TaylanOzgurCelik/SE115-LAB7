public class Student {

    public String name;
    public int age;

    public Student(){
        name="Null";
        age=18;
    }
    public Student(int age, String name){
        this.name=name;
        this.age=age;
    }
    public void  printStudentInfo(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);

    }

}

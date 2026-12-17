package labprograms.bookdriver01;
class Student1{
    int id;
    String name;
    int age;

    public Student1(int i, String n) {
        id = i;
        name = n;
    }

    public Student1(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }
    void display(){
        System.out.println(id+" "+name+" "+age);
    }
}

public class constructoroverloading {
    public static void main(String[] args) {
        Student1 s1=new Student1(23,"saketh");
        Student1 s3=new Student1(34,"kishor",20);
        s1.display();
        s3.display();

    }
}

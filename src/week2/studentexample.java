package week2;
class student{
    int id;
    String name;

    public student(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

public class studentexample {
    public static void main(String[] args) {
        student obj=new student("saketh",1);
        System.out.println(obj.name);
        System.out.println(obj.id);



    }
}

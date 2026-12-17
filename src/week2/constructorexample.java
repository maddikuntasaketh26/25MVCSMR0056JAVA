package week2;
class baby{
    String name;
    baby(String name){
        this.name=name;
    }
}

public class constructorexample {
    public static void main(String[] args) {
        baby obj = new baby("any");
        System.out.println(obj.name);

    }

}
/* constructor
two  types with parameters and without parameters
it is a special type of method(but not a method)
no return type
name sholud be same as class name
it is used to initialize an object
it is called when an object is created
 */
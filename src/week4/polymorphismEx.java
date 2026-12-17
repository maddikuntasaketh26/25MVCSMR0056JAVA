package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class polymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 30));
        System.out.println(obj.add(10, 10, 50));

    }

}
/*
polymorphism-2 types
complietime polymorphism (method overloading)
runtime polymorphism (method overriding)
complietime polymorphism (method overloading)
-------------------------------------------------------
same class
method name should be same
return type should be same
no parameters sholud be diffrernt
---------------------------------------------------------
Runtime polymorphism (method overriding)
method name should be same
return type should be same
no parameters sholud be same

 */

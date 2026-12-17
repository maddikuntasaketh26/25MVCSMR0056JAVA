package week3.stringtut;

public class stringEx {
    public static void main(String[] args) {
        String S=new String("SAKETH");
        String U=new String("SAKETH");

        System.out.println(S==U);
        System.out.println(S.equals(U));
    }
}
/*

string is immutable, it creates new object
2 ways to create object
1) string literal
2) new keyword
==checks address reference
.equal checks content value
 */

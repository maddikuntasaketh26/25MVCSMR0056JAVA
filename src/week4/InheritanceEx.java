package week4;
class sakethDad{
    int height(){
        return 6;
    }
}
class saketh extends sakethDad{
    int height(){
        return 7;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {
        saketh obj = new saketh();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class
total 5
1.single
2.multi level
3.hierarchial
java doesn't support multiple and hybrid
 */

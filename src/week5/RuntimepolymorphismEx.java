package week5;
class sakethdad{

    void laddu(){
        System.out.println("sakethdad won");
    }
}
class saketh extends sakethdad{
    void laddu(){
        System.out.println("saketh won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}


public class RuntimepolymorphismEx{
    public static void main(String[] args) {
      // sakethdad  obj1= new sakethdad();
      saketh obj2 = new saketh();
        sakethdad obj= new saketh();
        obj.laddu();
        obj2.jumka();

    }
}
/*
sakethdad obj= new saketh();
    reference actual object
 */
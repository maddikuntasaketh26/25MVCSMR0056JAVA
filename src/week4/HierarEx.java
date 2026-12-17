package week4;
class Mom{
    int height(){
        return 8;
    }

}
class sister extends Mom{
    int height(){
        return 7;
    }


}
class brother extends Mom{
    int height(){
        return 9;
    }


}
public class HierarEx {
    public static void main(String[] args) {
        brother obj=new brother();
        System.out.println(obj.height());
        sister obj1 = new sister();
        System.out.println(obj1.height());


    }
}

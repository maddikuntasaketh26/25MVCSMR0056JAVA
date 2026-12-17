package week2;
class cricket {
    int overs;
    void bowling(){
        System.out.println("bumra is bowling");
    }

}
public class cricketexample {
    public static void main(String[] args) {
        cricket obj = new cricket();
        obj.overs=20;
        obj.bowling();

    }

}

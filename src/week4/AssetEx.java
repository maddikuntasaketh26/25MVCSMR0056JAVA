package week4;
class raju{
    int asset(){
        return 10000000;
    }

}
class shnakar extends raju{
    int asset(){
        return 600000;
    }
}
public class AssetEx {
    public static void main(String[] args) {
        raju obj=new raju();
        System.out.println(obj.asset());


        shnakar obj1=new shnakar();
        System.out.println(obj1.asset());


    }
}

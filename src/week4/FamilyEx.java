package week4;
class Ammamma{
    void chubby(){
        System.out.println("so cute");
    }

}
class amma extends Ammamma{

}
class son extends amma{
   void engineer(){
       System.out.println(" i am a engineer");
   }


}


public class FamilyEx {
    public static void main(String[] args) {
        son obj=new son();
        obj.chubby();
        obj.engineer();

    }
}

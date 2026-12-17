package week5;
class sheruni{
    void eatingGame(){
        System.out.println("sheruni won");
    }

}
class PuliBidda extends sheruni{
    void eatingGame(){
        System.out.println("PuliBidda won");
    }

}
class PulichinnaBidda extends PuliBidda {
    void eatingGame() {
        System.out.println("PuliBidda won");
    }
    void ludoGame(){
        System.out.println("Pulichinnabidda won");
    }


    public class TigerFamliy {
        public static void main(String[] args) {
            sheruni obj =new PulichinnaBidda();
            obj.eatingGame();

        }
    }
}
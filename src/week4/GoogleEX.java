package week4;
class GoogleAccount{
    int id;
    String pwd;

    public int getId() {
        return id;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
}

public class GoogleEX {
    public static void main(String[] args) {

        GoogleAccount obj=new GoogleAccount(101,"1234");
        obj.setPwd("1234");
        System.out.println(obj.pwd);

    }
}
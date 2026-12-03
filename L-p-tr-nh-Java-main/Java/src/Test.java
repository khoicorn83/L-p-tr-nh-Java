public class Test extends Exception{
    priavte final String maLoi;

    public Test(String maLoi, String message){
        super(message);
        this.maLoi = maLoi;
    }

    public Test(String maLoi, String message,Throwable cause){
        super(message, cause);
        this.maLoi = maLoi;
    }

    public String getMaLoi(){
        return maLoi;
    }
}
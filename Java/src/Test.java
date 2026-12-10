public class Test extends Exception{
    private final String maLoi;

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
public class ButChi extends But {

    private String doCungChi;
    private boolean coTheThayNgoi;
    private String loaiChi;

    ButChi(String MABUT, String TENBUT, String THUONGHIEU, String MAUSAC, double GIABAN, int SOLUONGTON, String DOCUNGCHI, String LOAICHI, boolean COTHETHAYNGOI){
        super(MABUT, TENBUT, THUONGHIEU, MAUSAC, GIABAN, SOLUONGTON);
        this.doCungChi = DOCUNGCHI;
        this.coTheThayNgoi = COTHETHAYNGOI;
        this.loaiChi = LOAICHI;
    }

    public void gotBut(){
        if(!coTheThayNgoi){
            System.out.println("Da got but!");
        } else {
            System.out.println("Khong the got but!");
        }
    }

    public void thayNgoiChi(){
        if(coTheThayNgoi){
            System.out.println("Da thay ngoi chi!");
        } else {
            System.out.println("Khong the thay ngoi chi!");
        }
    }
}
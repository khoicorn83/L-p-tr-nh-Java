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
}

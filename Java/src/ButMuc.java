public class ButMuc extends But{

    private String mauMuc;
    private boolean coTheThayRuot;
    private String loaiDauBi;

    ButMuc(String MABUT, String TENBUT, String THUONGHIEU, String MAUSAC, double GIABAN, int SOLUONGTON, String MAUMUC, boolean COTHETHAYRUOT, String LOAIDAUBI){
        super(MABUT, TENBUT, THUONGHIEU, MAUSAC, GIABAN, SOLUONGTON);
        this.mauMuc = MAUMUC;
        this.coTheThayRuot = COTHETHAYRUOT;
        this.loaiDauBi = LOAIDAUBI;
    }
}

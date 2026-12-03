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
    
    public void thayRuotMuc(){
        if(coTheThayRuot){
            System.out.println("Da thay ruot muc!");
        } else {
            System.out.println("Khong the thay ruot muc!");
        }
    }
    
    ppublic void bomMuc(){
        if(!coTheThayRuot){
            System.out.println("Da bom muc!");
        } else {
            System.out.println("Khong the bom muc!");
        }
    }
}

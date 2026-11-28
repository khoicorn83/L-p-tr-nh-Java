public class But{
    class But{
        Scanner sc = new Scanner(System.in);

        protected String maBut;
        protected String tenBut;
        protected String thuongHieu;
        protected String mauSac;
        protected double giaBan;
        protected int soLuongTon ;

        But(String MABUT, String TENBUT, String THUONGHIEU, String MAUSAC, double GIABAN, int SOLUONGTON){
            this.maBut = MABUT;
            this.tenBut = TENBUT;
            this.thuongHieu = THUONGHIEU;
            this.mauSac = MAUSAC;
            this.giaBan = GIABAN;
            this.soLuongTon = SOLUONGTON;
        }

        public void setGiaBan(double gia_Moi){
            this.giaBan = gia_Moi;
        }

        public void setSoLuongTon(double ton_Moi){
            this.soLuongTon = ton_Moi;
        }

        public void hienThiThongTin (){
            System.out.print("[" + maBut +"]\t" + tenBut + "\t" + thuongHieu + "\t" + mauSac + "\t" + giaBan + "\t" + soLuongLon);
        }

        public bool kiemTraTonKho() {
            return soLuongTon > 0;
        }

        public void capNhatGia(){
            System.out.print("Cap nhat gia moi: ");
            double gia_New = Double.parseDouble(sc.nextLine());
            if(gia_New > 0) setGiaBan(gia_New);
            else println("Loi! Gia phai > 0!");
        }

        public void nhapHang(){
            System.out.print("Nhap them so luong hang: ");
            int so_luong_them = Interger.parseInt(sc.nextLine());
            if(so_luong_them > 0) setsoLuongTon(so_luong_them);
            else println("Loi! So luong phai > 0!");
        }
    }
}
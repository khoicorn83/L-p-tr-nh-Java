import java.util.Scanner;

public abstract class But implements IAction{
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

        public void setSoLuongTon(int ton_Moi){
            this.soLuongTon = ton_Moi;
        }

        public void hienThiThongTin (){
            System.out.print("[" + maBut +"]\t" + tenBut + "\t" + thuongHieu + "\t" + mauSac + "\t" + giaBan + "\t" + soLuongTon);
        }

        public int kiemTraTonKho() {
            return soLuongTon;
        }

        public void capNhatGia(){
            System.out.print("Cap nhat gia moi: ");
            double gia_New = Double.parseDouble(sc.nextLine());
            if(gia_New > 0) setGiaBan(gia_New);
            else System.out.println("Loi! Gia phai > 0!");
        }

        public void nhapHang(){
            System.out.print("Nhap so luong hang nhap: ");
            int so_luong_them = Integer.parseInt(sc.nextLine());
            if(so_luong_them > 0) setSoLuongTon(so_luong_them + soLuongTon);
            else System.out.println("Loi! So luong phai > 0!");
        }

        public void xuatBan(){
            int hang_ton = kiemTraTonKho();
            if(hang_ton != 0){
                System.out.println("Hang trong kho con: " + hang_ton);
                System.out.println("Nhap so luong hang xuat: ");
                int so_luong_xuat = Integer.parseInt(sc.nextLine());

                if(hang_ton >= so_luong_xuat){
                    System.out.println("Xuat hang thanh cong!");
                    System.out.println("Hang ton con: " + (hang_ton - so_luong_xuat));
                    setSoLuongTon(hang_ton - so_luong_xuat);
                } else {
                    System.out.println("Khong du hang de xuat!");
                }
            } else {
                System.out.println("Khong con hang ton!");
            }
        }

        public double tinhGiaTriTonKho(){
            return giaBan * soLuongTon;
        }
}
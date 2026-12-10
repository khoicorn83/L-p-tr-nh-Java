import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<But> danhSachBut = new ArrayList<>();
        int choice = -1;

        while(choice != 0){
            System.out.println("------MENU------");
            System.out.println("0. Dung chuong trinh");
            System.out.println("1. Them but muc");
            System.out.println("2. Them but chi");
            System.out.println("3. In danh sach but");
            System.out.print("Nhap lua chon: ");
            // System.out.println("");
            choice = Integer.parseInt(sc.nextLine());

            switch(choice){
                case 0:
                    System.out.println("Dung chuong trinh!");
                    break;

                case 1:
                    // themBut();
            }
        }
    }
}
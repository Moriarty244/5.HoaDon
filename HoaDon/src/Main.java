import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("=== NHẬP THÔNG TIN ĐẶT PHÒNG ===");
        
        try {
            System.out.print("Nhập ngày nhận phòng (dd/MM/yyyy): ");
            String strNgayNhan = scanner.nextLine();
            LocalDate ngayNhan = LocalDate.parse(strNgayNhan, formatter);

            System.out.print("Nhập ngày trả phòng (dd/MM/yyyy): ");
            String strNgayTra = scanner.nextLine();
            LocalDate ngayTra = LocalDate.parse(strNgayTra, formatter);

            System.out.print("Nhập giá phòng/ngày (VNĐ): ");
            double giaPhong = scanner.nextDouble();
            Phong phong = new Phong();
            phong.gia = giaPhong;

            System.out.print("Nhập số lượng dịch vụ đã dùng: ");
            int soLuongDV = scanner.nextInt();
            
            ArrayList<DichVu> danhSachDV = new ArrayList<>();
            for (int i = 0; i < soLuongDV; i++) {
                System.out.print("Nhập giá tiền của dịch vụ thứ " + (i + 1) + " (VNĐ): ");
                DichVu dv = new DichVu();
                dv.gia = scanner.nextDouble();
                danhSachDV.add(dv);
            }
            
            DatPhong dp = new DatPhong();
            dp.ngayNhan = ngayNhan;
            dp.ngayTra = ngayTra;
            dp.phong = phong;
            dp.danhSachDichVu = danhSachDV;

            HoaDonService service = new HoaDonService();
            HoaDon hd = service.taoHoaDon(dp);

            System.out.println("\n=== HÓA ĐƠN THANH TOÁN ===");
            long soNgay = dp.ngayTra.toEpochDay() - dp.ngayNhan.toEpochDay();
            System.out.println("Số ngày lưu trú: " + soNgay + " ngày");
            System.out.println("Tổng tiền cần thanh toán: " + hd.tongTien + " VNĐ");

        } catch (Exception e) {
            System.out.println("Lỗi: Bạn đã nhập sai định dạng ngày tháng hoặc chữ/số. Vui lòng chạy lại!");
        } finally {
            scanner.close();
        }
    }
}
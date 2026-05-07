import java.time.LocalDate;
import java.util.List;

public class HoaDonService {
    public String maHoaDon;
    public DatPhong datPhong;
    public double tongTien;

    public double tinhTien(DatPhong dp) {
        long soNgay = dp.ngayTra.toEpochDay() - dp.ngayNhan.toEpochDay();
        double tienPhong = soNgay * dp.phong.gia;

        double tienDV = 0;
        for (DichVu dv : dp.danhSachDichVu) {
            tienDV += dv.gia;
        }

        return tienPhong + tienDV;
    }

    public HoaDon taoHoaDon(DatPhong dp) {
        HoaDon hd = new HoaDon();
        hd.datPhong = dp;
        hd.tongTien = tinhTien(dp);
        return hd;
    }
}

class HoaDon {
    public String maHoaDon;
    public DatPhong datPhong;
    public double tongTien;
}

class DatPhong {
    public LocalDate ngayNhan; 
    public LocalDate ngayTra;
    public Phong phong;
    public List<DichVu> danhSachDichVu;
}

class Phong {
    public double gia;
}

class DichVu {
    public double gia;
}
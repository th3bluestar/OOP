package de12;

public abstract class NhanVien {
    protected String hoTen;
    protected int thamNien;
    protected String queQuan;
    protected double sogiolamViec;
    public static final double LUONG_GIO = 100000;

    public NhanVien() {
    }

    public NhanVien(String hoTen, int thamNien, String queQuan, double sogiolamViec) {
        this.hoTen = hoTen;
        this.thamNien = thamNien;
        this.queQuan = queQuan;
        this.sogiolamViec = sogiolamViec;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getThamNien() {
        return thamNien;
    }

    public void setThamNien(int thamNien) {
        this.thamNien = thamNien;
    }

    public String getQueQuan() {
        return queQuan;
    }

    public void setQueQuan(String queQuan) {
        this.queQuan = queQuan;
    }

    public double getSogiolamViec() {
        return sogiolamViec;
    }

    public void setSogiolamViec(double sogiolamViec) {
        this.sogiolamViec = sogiolamViec;
    }
    
    public abstract double tinhLuong();
    
    public abstract Object[] toRow();

    @Override
    public String toString() {
        return "NhanVien{" + "hoTen=" + hoTen + ", thamNien=" + thamNien + ", queQuan=" + queQuan + ", sogiolamViec=" + sogiolamViec + '}';
    }
}

package de12;

/**
 *
 * @author Duc Trung
 */
public class NhanVienBep extends NhanVien {

    private boolean isBepTruong;
    private double thuongCV;

    public NhanVienBep(String hoTen, int thamNien, String queQuan, double sogiolamViec, boolean isBepTruong, double thuongCV) {
        super(hoTen, thamNien, queQuan, sogiolamViec);
        this.isBepTruong = isBepTruong;
        this.thuongCV = thuongCV;
    }

    public boolean isIsBepTruong() {
        return isBepTruong;
    }

    public void setIsBepTruong(boolean isBepTruong) {
        this.isBepTruong = isBepTruong;
    }

    public double getThuongCV() {
        return thuongCV;
    }

    public void setThuongCV(double thuongCV) {
        this.thuongCV = thuongCV;
    }

    
    
    @Override
    public double tinhLuong() {
        double luong = sogiolamViec * LUONG_GIO;
        if (isBepTruong) {
            return luong + thuongCV;
        } else {
            return luong;
        }
    }

    @Override
    public Object[] toRow() {
        return new Object[]{hoTen,
            thamNien,
            queQuan,
            sogiolamViec,
            (isBepTruong ? "Bếp Trưởng" : "Phụ Bếp"),
            String.format("%,.2f", thuongCV),
            String.format("%,.2f", tinhLuong())};
    }

    @Override
    public String toString() {
        return super.toString() 
                + (isBepTruong ? ", Bếp Trưởng" : ", Phụ Bếp") 
                + String.format(", %,.2f", thuongCV) 
                + String.format(", %,.2f", tinhLuong());
    }

}

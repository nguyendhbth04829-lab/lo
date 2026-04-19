package vn.fpoly.demo24.methods;

public class MyUtil {
    public double kiemtra(double diem){
        if (diem >= 9.0){
            throw new IllegalArgumentException("xuat sac");
        } else if (diem>= 7.0&&diem<9.0) {
            throw new IllegalArgumentException("gioi");
        } else if (diem>=5.0&&diem <7.0) {
            throw new IllegalArgumentException("Trung binh");
        } else {
            throw new IllegalArgumentException("Yeu");
        }

    }
}

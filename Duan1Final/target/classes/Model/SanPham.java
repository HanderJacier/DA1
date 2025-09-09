/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author 1
 */
public class SanPham {
    private String masp;
    private String tensp;
    private int soluongsp;
    private double giabansp;
    private String hinhsp;

    @Override
    public String toString() {
        return "SanPham{" + "masp=" + masp + ", tensp=" + tensp + ", soluongsp=" + soluongsp + ", giabansp=" + giabansp + ", hinhsp=" + hinhsp + '}';
    }

    public SanPham() {
    }

    public SanPham(String masp, String tensp, int soluongsp, double giabansp, String hinhsp) {
        this.masp = masp;
        this.tensp = tensp;
        this.soluongsp = soluongsp;
        this.giabansp = giabansp;
        this.hinhsp = hinhsp;
    }

    public String getMasp() {
        return masp;
    }

    public void setMasp(String masp) {
        this.masp = masp;
    }

    public String getTensp() {
        return tensp;
    }

    public void setTensp(String tensp) {
        this.tensp = tensp;
    }

    public int getSoluongsp() {
        return soluongsp;
    }

    public void setSoluongsp(int soluongsp) {
        this.soluongsp = soluongsp;
    }

    public double getGiabansp() {
        return giabansp;
    }

    public void setGiabansp(double giabansp) {
        this.giabansp = giabansp;
    }

    public String getHinhsp() {
        return hinhsp;
    }

    public void setHinhsp(String hinhsp) {
        this.hinhsp = hinhsp;
    }
}

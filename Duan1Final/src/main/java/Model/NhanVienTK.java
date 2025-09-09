/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author skaha
 */
public class NhanVienTK {
    private String manv;
    private String tennv;
    private int nam;
    private int thang;
    private int sohoadon;

    public NhanVienTK() {
    }

    public NhanVienTK(String manv, String tennv, int nam, int thang, int sohoadon) {
        this.manv = manv;
        this.tennv = tennv;
        this.nam = nam;
        this.thang = thang;
        this.sohoadon = sohoadon;
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getTennv() {
        return tennv;
    }

    public void setTennv(String tennv) {
        this.tennv = tennv;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getSohoadon() {
        return sohoadon;
    }

    public void setSohoadon(int sohoadon) {
        this.sohoadon = sohoadon;
    }

    @Override
    public String toString() {
        return "NhanVienTK{" + "manv=" + manv + ", tennv=" + tennv + ", nam=" + nam + ", thang=" + thang + ", sohoadon=" + sohoadon + '}';
    }
    
}

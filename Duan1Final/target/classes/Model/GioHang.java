/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Hander
 */
public class GioHang {
    private String ID;
    private String mahd;
    private String masp;
    private int soluongsp;
    private double giabansp;

    public GioHang(String ID, String mahd, String masp, int soluongsp, double giabansp) {
        this.ID = ID;
        this.mahd = mahd;
        this.masp = masp;
        this.soluongsp = soluongsp;
        this.giabansp = giabansp;
    }

    public GioHang() {
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMahd() {
        return mahd;
    }

    public void setMahd(String mahd) {
        this.mahd = mahd;
    }

    public String getMasp() {
        return masp;
    }

    public void setMasp(String masp) {
        this.masp = masp;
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

    
}

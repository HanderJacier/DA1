/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;
/**
 *
 * @author skaha
 */

public class HoaDon {
    private String mahd;
    private String makh;
    private Date ngayLapHD;
    private String manv;
    private double tonggia;

    public HoaDon() {
    }

    public HoaDon(String mahd, String makh, Date ngayLapHD, String manv, Double tonggia) {
        this.mahd = mahd;
        this.makh = makh;
        this.ngayLapHD = ngayLapHD;
        this.manv = manv;
        this.tonggia = tonggia;
    }

    public String getMahd() {
        return mahd;
    }

    public void setMahd(String mahd) {
        this.mahd = mahd;
    }

    public String getMakh() {
        return makh;
    }

    public void setMakh(String makh) {
        this.makh = makh;
    }

    public Date getNgayLapHD() {
        return ngayLapHD;
    }

    public void setNgayLapHD(Date ngayLapHD) {
        this.ngayLapHD = ngayLapHD;
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public double getTonggia() {
        return tonggia;
    }

    public void setTonggia(Double tonggia) {
        this.tonggia = tonggia;
    }

}
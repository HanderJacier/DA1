/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author skaha
 */

public class HoaDonCT {
    private String mahdct;
    private String mahd;
    private String masphdct;
    private int soluongsphd;
    private double giabansphd;

    public HoaDonCT(String mahdct, String mahd, String masphdct, int soluongsphd, double giabansphd) {
        this.mahdct = mahdct;
        this.mahd = mahd;
        this.masphdct = masphdct;
        this.soluongsphd = soluongsphd;
        this.giabansphd = giabansphd;
    }

    public HoaDonCT() {
    }

    public String getMahdct() {
        return mahdct;
    }

    public void setMahdct(String mahdct) {
        this.mahdct = mahdct;
    }

    public String getMahd() {
        return mahd;
    }

    public void setMahd(String mahd) {
        this.mahd = mahd;
    }

    public String getMasphdct() {
        return masphdct;
    }

    public void setMasphdct(String masphdct) {
        this.masphdct = masphdct;
    }

    public int getSoluongsphd() {
        return soluongsphd;
    }

    public void setSoluongsphd(int soluongsphd) {
        this.soluongsphd = soluongsphd;
    }

    public double getGiabansphd() {
        return giabansphd;
    }

    public void setGiabansphd(double giabansphd) {
        this.giabansphd = giabansphd;
    }

    @Override
    public String toString() {
        return "HoaDonCT{" +
                "mahdct='" + mahdct + '\'' +
                ", mahd='" + mahd + '\'' +
                ", masphdct='" + masphdct + '\'' +
                ", soluongsphd=" + soluongsphd +
                ", giabansphd=" + giabansphd +
                '}';
    }
}


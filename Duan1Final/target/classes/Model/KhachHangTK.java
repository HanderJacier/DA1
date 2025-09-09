/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author skaha
 */
public class KhachHangTK {
    private String makh;
    private String tenkh;
    private int sohoadon;

    public KhachHangTK() {
    }

    public KhachHangTK(String makh, String tenkh, int sohoadon) {
        this.makh = makh;
        this.tenkh = tenkh;
        this.sohoadon = sohoadon;
    }

    public String getMakh() {
        return makh;
    }

    public void setMakh(String makh) {
        this.makh = makh;
    }

    public String getTenkh() {
        return tenkh;
    }

    public void setTenkh(String tenkh) {
        this.tenkh = tenkh;
    }

    public int getSohoadon() {
        return sohoadon;
    }

    public void setSohoadon(int sohoadon) {
        this.sohoadon = sohoadon;
    }

    @Override
    public String toString() {
        return "KhachHangTK{" + "makh=" + makh + ", tenkh=" + tenkh + ", sohoadon=" + sohoadon + '}';
    }
    
}

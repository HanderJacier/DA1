/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author skaha
 */

public class DoanhThu {
    private String masp;
    private String tensanpham;
    private int soluong;
    private int daban;
    private int conlai;
    private double tongthunhap;

    public DoanhThu() {
    }

    public DoanhThu(String masp, String tensanpham, int soluong, int daban, int conlai, double tongthunhap) {
        this.masp = masp;
        this.tensanpham = tensanpham;
        this.soluong = soluong;
        this.daban = daban;
        this.conlai = conlai;
        this.tongthunhap = tongthunhap;
    }

    public String getMaSP() {
        return masp;
    }

    public void setMaSP(String maSP) {
        this.masp = maSP;
    }

    public String getTensanpham() {
        return tensanpham;
    }

    public void setTensanpham(String tensanpham) {
        this.tensanpham = tensanpham;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public int getDaban() {
        return daban;
    }

    public void setDaban(int daban) {
        this.daban = daban;
    }

    public int getConlai() {
        return conlai;
    }

    public void setConlai(int conlai) {
        this.conlai = conlai;
    }

    public double getTongthunhap() {
        return tongthunhap;
    }

    public void setTongthunhap(double tongthunhap) {
        this.tongthunhap = tongthunhap;
    }

    @Override
    public String toString() {
        return "DoanhThu{" + "maSP=" + masp + ", tensanpham=" + tensanpham + ", soluong=" + soluong + ", daban=" + daban + ", conlai=" + conlai + ", tongthunhap=" + tongthunhap + '}';
    }

    
}


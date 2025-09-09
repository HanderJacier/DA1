/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Vũ Duy
 */
public class NhanVien {
    private String maNV;
    private String tenNV;
    private String sdtNV;
    private String emailNV;
    private String cccdNV;
    private String diaChiNV;

    public NhanVien() {
    }

    public NhanVien(String maNV, String tenNV, String sdtNV, String emailNV, String cccdNV, String diaChiNV) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.sdtNV = sdtNV;
        this.emailNV = emailNV;
        this.cccdNV = cccdNV;
        this.diaChiNV = diaChiNV;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public String getSdtNV() {
        return sdtNV;
    }

    public void setSdtNV(String sdtNV) {
        this.sdtNV = sdtNV;
    }

    public String getEmailNV() {
        return emailNV;
    }

    public void setEmailNV(String emailNV) {
        this.emailNV = emailNV;
    }

    public String getCccdNV() {
        return cccdNV;
    }

    public void setCccdNV(String cccdNV) {
        this.cccdNV = cccdNV;
    }

    public String getDiaChiNV() {
        return diaChiNV;
    }

    public void setDiaChiNV(String diaChiNV) {
        this.diaChiNV = diaChiNV;
    }

    @Override
    public String toString() {
        return "NhanVien{" + "maNV=" + maNV + ", tenNV=" + tenNV + ", sdtNV=" + sdtNV + ", emailNV=" + emailNV + ", cccdNV=" + cccdNV + ", diaChiNV=" + diaChiNV + '}';
    }
    
    
}

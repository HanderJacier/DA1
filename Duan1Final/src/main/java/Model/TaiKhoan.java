/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Gygabyte
 */
public class TaiKhoan {
    private String matk;
    private String mktk;
    private boolean vaitrotk;
    private String manv;
    private String hinhtk;

    public TaiKhoan() {
    }

    public TaiKhoan(String mtk, String mktk, Boolean vaitrotk, String manv, String hinhtk) {
        this.matk = mtk;
        this.mktk = mktk;
        this.vaitrotk = vaitrotk;
        this.manv = manv;
        this.hinhtk = hinhtk;
    }

    public String getMatk() {
        return matk;
    }

    public void setMatk(String mtk) {
        this.matk = mtk;
    }

    public String getMktk() {
        return mktk;
    }

    public void setMktk(String mktk) {
        this.mktk = mktk;
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getHinhtk() {
        return hinhtk;
    }

    public void setHinhtk(String hinhtk) {
        this.hinhtk = hinhtk;
    }

    public boolean isVaitrotk() {
        return vaitrotk;
    }

    public void setVaitrotk(boolean vaitrotk) {
        this.vaitrotk = vaitrotk;
    }


}

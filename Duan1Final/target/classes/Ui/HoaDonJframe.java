/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Ui;

import Dao.GioHangDao;
import Dao.HoaDonCTDAO;
import Dao.HoaDonDAO;
import Dao.KhachHangDAO;
import Dao.SanPhamDao;
import Model.GioHang;
import Model.HoaDon;
import Model.HoaDonCT;
import Model.KhachHang;
import Model.SanPham;
import Ultils.XAuth;
import Ultils.XDate;
import Ultils.XDialog;
import Ultils.XImage;
import Ultils.XValidate;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Hander
 */
public class HoaDonJframe extends javax.swing.JFrame {

    /**
     * Creates new form HoaDon
     */
    public HoaDonJframe() {
        initComponents();
        setLocationRelativeTo(null);
        init();
    }
    
    ArrayList<String> listHD = new ArrayList<>();
    ArrayList<String> listHDCT = new ArrayList<>();
    ArrayList<String> listSP = new ArrayList<>();
    ArrayList<String> listKH = new ArrayList<>();
    ArrayList<String> listGH = new ArrayList<>();
    HoaDonDAO HDDao = new HoaDonDAO();
    GioHangDao GHDao = new GioHangDao();
    HoaDonCTDAO HDCTDao = new HoaDonCTDAO();
    SanPhamDao SPDao = new SanPhamDao();
    KhachHangDAO KHDao = new KhachHangDAO();
    DecimalFormat df = new DecimalFormat("#,##0 VND");
    int rowHD = 0;
    int rowTam = 0;
    int rowHDCT = 0;
    

    
    public void init(){
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        setIconImage(XImage.getAppIcon());
        setTitle("Quản Lý Hóa Đơn");
        setLocationRelativeTo(null);
        fillTableHDCT("");
        fillToListKH("");
        fillToListSP("");
        fillTableHD("");
        fillTableGH();
        closeList();
        role();
        set();
    }
    
    
    public void role(){

        if(XAuth.user == null){
            XDialog.alert(this, "Vui Lòng Đăng Nhập");
            System.exit(0);
        }

        
        if(XAuth.user.isVaitrotk()){
            btnXoa.setVisible(true);
            btnXoa1.setVisible(true);
        }else{
            btnXoa.setVisible(false);
            btnXoa1.setVisible(false);
        }
    }

    void set(){
        txtMaHD.setToolTipText("Mã hóa đơn");
        txtMaKH.setToolTipText("Mã khách hàng");
        txtNgLapHD.setToolTipText("Ngày lập hóa đơn");
        txtMaNV.setToolTipText("Mã nhân viên");
        txtMaHĐCT1.setToolTipText("Mã hóa đơn chi tiết");
        txtMahoadon1.setToolTipText("Mã Hóa Đơn CT Hoặc STT");
        txtMaSPHĐCT1.setToolTipText(("Mã sản phẩm"));
        txtSoluongSPHĐ1.setToolTipText("Số lượng sản phẩm");
        txtGiabanSPHĐ1.setToolTipText("Giá bán sản phẩm trong hóa đơn chi tiết");
    }
    
    // Hàm định dạng số tiền
    private String formtien(double amount) {
        if (amount >= 1_000_000_000_000L) {
            return String.format("%.1f nghìn tỷ VND", amount / 1_000_000_000_000L);
        } else if (amount >= 1_000_000_000) {
            return String.format("%.1f tỷ VND", amount / 1_000_000_000);
        } else if (amount >= 1_000_000) {
            return String.format("%.1f triệu VND", amount / 1_000_000);
        } else if (amount >= 1_000) {
            return String.format("%.1f nghìn VND", amount / 1_000);
        } else {
            return String.format("%.0f VND", amount);
        }
    }
    
    
    /**
     * 3 Chức Năng Fill
     */
    void fillToListSP(String Key){
       DefaultListModel<String> MaSP = new DefaultListModel<>();
       try {
           int i = 0;
           List<SanPham> list = SPDao.selectByKeyword(Key);
           for (SanPham SP : list) {
               MaSP.addElement(SP.getTensp());
               listSP.add(SP.getTensp());
           }
           lstSP.clearSelection();
           lstSP.setModel(MaSP);
       } catch (Exception e) {
           e.printStackTrace();
           JOptionPane.showMessageDialog(this, "Lỗi truy vấn dữ liệu!");
       }
    }


    void fillToListKH(String Key){
       DefaultListModel<String> MaKH = new DefaultListModel<>();
       try {
           int i = 0;
           List<KhachHang> list = KHDao.selectByKeyword(Key);
           for(KhachHang a: list){
               MaKH.addElement(doiMaKH_SDT_TenKH(a.getMaKH()));
               listKH.add(a.getSdtKH());
           }
           lstKH.clearSelection();
           lstKH.setModel(MaKH);
       } catch (Exception e) {
           e.printStackTrace();
           JOptionPane.showMessageDialog(this, "Lỗi truy vấn dữ liệu!");
       }
    }


    void fillTableHDCT(String Key) {
        listHDCT.clear();
        DefaultTableModel model = (DefaultTableModel) tblHoadonchitiet.getModel();
        model.setRowCount(0);
        try {
            int i = 0;
            List<HoaDonCT> list = HDCTDao.searchByKeyword(Key);
            for (HoaDonCT hdct : list) {
                Object[] row = {
                    i++,
                    hdct.getMahdct(),
                    hdct.getMahd(),
                    doiMaSP_TenSP(hdct.getMasphdct()),
                    hdct.getSoluongsphd(),
                    formtien(hdct.getGiabansphd())
                };
                model.addRow(row);
                listHDCT.add(hdct.getMahdct());
            }
        } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi truy vấn dữ liệu!");
        }
    }
       
        
    void fillTableHD(String Key) {
        DefaultTableModel model = (DefaultTableModel) tblHoadon.getModel();
        model.setRowCount(0);
        listHD.clear();
        try {
            int i = 0;
            List<Model.HoaDon> list = HDDao.selectByKeyword(Key);
            for (Model.HoaDon nh : list) {
                Object[] row = {
                    i++,
                    nh.getMahd(),
                    doiMaKH_SDT(nh.getMakh()),
                    XDate.toString(nh.getNgayLapHD()),
                    nh.getManv(),
                    formtien(nh.getTonggia()),
                };
                model.addRow(row);
                this.listHD.add(nh.getMahd());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    void fillTableGH() {
        DefaultTableModel model = (DefaultTableModel) tblTam.getModel();
        model.setRowCount(0);
        listGH.clear();
        try {
            int i = 0;
            List<GioHang> list = GHDao.selectAll();
            for (GioHang nh : list) {
                Object[] row = {
                    nh.getID(),
                    nh.getMahd(),
                    doiMaSP_TenSP(nh.getMasp()),
                    nh.getSoluongsp(),
                    formtien(nh.getGiabansp()),
                };
                model.addRow(row);
                this.listGH.add(nh.getID());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
    
        
        
        /**
         * 2 Bảng Get Form Lấy Form Từ Text
         * @return 
         */

    private HoaDon getFormHD() {
        HoaDon hd = new HoaDon();
        hd.setMahd(txtMaHD.getText());
        hd.setMakh(doiSDT_MaKH(txtMaKH.getText()));
        return hd;
    }
    
    
    private HoaDonCT getFormHDCT_GH(GioHang modelHD) {
        HoaDonCT Model = new HoaDonCT();
        Model.setMahdct(modelHD.getID());
        Model.setMahd(modelHD.getMahd());
        Model.setMasphdct(modelHD.getMasp());
        Model.setSoluongsphd(modelHD.getSoluongsp());
        Model.setGiabansphd(modelHD.getGiabansp());
        return Model;
    }
    
    
    private HoaDonCT getFormHDCT() {
        HoaDonCT hdct = new HoaDonCT();
        hdct.setMahdct(txtMaHĐCT1.getText().trim());
        hdct.setMahd(txtMahoadon1.getText().trim());
        hdct.setMasphdct(doiTenSP_MaSP(txtMaSPHĐCT1.getText().trim()));
        hdct.setSoluongsphd(Integer.parseInt(txtSoluongSPHĐ1.getText().trim()));
        hdct.setGiabansphd(Double.parseDouble(txtGiabanSPHĐ1.getText().trim()));
        return hdct;
    }
    
    
    private GioHang getFormGH() {
        GioHang hdct = new GioHang();
        hdct.setID(txtMaHĐCT1.getText().trim());
        hdct.setMahd(txtMahoadon1.getText().trim());
        hdct.setMasp(doiTenSP_MaSP(txtMaSPHĐCT1.getText().trim()));
        hdct.setSoluongsp(Integer.parseInt(txtSoluongSPHĐ1.getText().trim()));
        hdct.setGiabansp(Double.parseDouble(txtGiabanSPHĐ1.getText().trim()));
        return hdct;
    }
    
    
    
    /**
     * 2 Class Clear Form
     */

    private void ClearTam(){
        GHDao.clear();
        XDialog.alert(this, "Làm Mới Giỏ Hàng Thành Công");
        fillTableGH();
    }
    
    private void ClearHD(){
            txtMaHD.setText("");
            txtMaKH.setText("");
            txtMaNV.setText("");
            txtNgLapHD.setText("");
            txtTongGia.setText("");
    }
    
    private void ClearHDCT(){
        txtMaHĐCT1.setText("");
        txtMahoadon1.setText("");
        txtMaSPHĐCT1.setText("");
        txtSoluongSPHĐ1.setText("");
        txtGiabanSPHĐ1.setText("");
    }
    
    private void ClearHDCT1(){
        txtMaHĐCT1.setText("");
//        txtMahoadon1.setText("");
        txtMaSPHĐCT1.setText("");
        txtSoluongSPHĐ1.setText("");
        txtGiabanSPHĐ1.setText("");
    }

    

    
    
    
/**
 * 2 Bảng Đổi Dữ Liệu
 * @param Masp
 * @return 
 */
    private String doiMaSP_TenSP(String Masp){
        SanPham sp = new SanPham();
        sp = SPDao.selectById(Masp);
        return sp.getTensp();
    }

    private String doiTenSP_MaSP(String Tensp){
        SanPham sp = new SanPham();
        sp = SPDao.selectByTenSP(Tensp);
        return sp.getMasp();
    }
    
    private String doiSDT_MaKH(String SDT){
        KhachHang sp = new KhachHang();
        sp = KHDao.selectBySDT(SDT);
        return sp.getMaKH();
    }
    
    private String doiMaKH_SDT(String SDT){
        KhachHang sp = new KhachHang();
        sp = KHDao.selectById(SDT);
        return sp.getSdtKH();
    }

    private String doiMaKH_SDT_TenKH(String SDT){
        KhachHang sp = new KhachHang();
        sp = KHDao.selectById(SDT);
        return "("+ sp.getTenKH() + ") " + sp.getSdtKH();
    }
    

    
    
    /**
     * 2 Bảng Set Form Lấy Form Từ Bảng Ra Text
     */

    private void SetFormHD(HoaDon hd) {
        txtMaHD.setText(hd.getMahd());
        txtMaKH.setText(doiMaKH_SDT(hd.getMakh()));
        txtMaNV.setText(hd.getManv());
        txtNgLapHD.setText(hd.getNgayLapHD().toString());
        txtMahoadon1.setText(hd.getMahd());
        txtTongGia.setText(String.format("%,.0f", hd.getTonggia()));
    }
    
    private void SetFormHDCT(HoaDonCT hdct) {
        txtMaHĐCT1.setText(hdct.getMahdct());
        txtMahoadon1.setText(hdct.getMahd());
        txtMaSPHĐCT1.setText(doiMaSP_TenSP(hdct.getMasphdct()));
        txtSoluongSPHĐ1.setText(String.valueOf(hdct.getSoluongsphd()));
        txtGiabanSPHĐ1.setText(String.format("%,.0f",hdct.getGiabansphd()));
    }
    
    private void SetFormListKH(String a){
        String SDT = a.substring(a.length()-10);
        txtMaKH.setText(SDT);
    }
    
    private void SetFormListSP(String a){
        txtMaSPHĐCT1.setText(a);
        SanPham list = SPDao.selectById(doiTenSP_MaSP(a).toString());
        txtGiabanSPHĐ1.setText(String.valueOf(list.getGiabansp()));
    }
    
    private void SetFormGH(GioHang hdct) {
        txtMaHĐCT1.setText(hdct.getID());
        txtMahoadon1.setText(hdct.getMahd());
        txtMaSPHĐCT1.setText(doiMaSP_TenSP(hdct.getMasp()));
        txtSoluongSPHĐ1.setText(String.valueOf(hdct.getSoluongsp()));
        txtGiabanSPHĐ1.setText(String.format("%,.0f",hdct.getGiabansp()));
    }
    
    
    
    
    
    
    /**
     * @ Bảng Edit
     */
    
    private void editHD() {
        String manh = (String) tblHoadon.getValueAt(rowHD, 1);
        HoaDon nh = HDDao.selectById(manh);
        this.SetFormHD(nh);
        this.fillTableHD("");
        this.fillTableHDCT(manh);
        tabHD.setSelectedIndex(0);
    }
    
    private void editHDCT() {
        String manhct = (String) tblHoadonchitiet.getValueAt(rowHDCT, 1);
        HoaDonCT nh = HDCTDao.selectById(manhct);
        this.SetFormHDCT(nh);
        this.fillTableHDCT("");
        tabHDCT.setSelectedIndex(0);
    }
    

    private void editGH() {
        String manhct = (String) tblTam.getValueAt(rowTam, 0);
        GioHang nh = GHDao.selectById(manhct);
        this.SetFormGH(nh);
        this.fillTableHDCT("");
    }
    
    
    
    
/**
 * 2 Bảng Thêm Dữ Liệu
 */

    private void insertHD() {
        HoaDon modelHD = getFormHD();
        try {
            if(XAuth.isLogin()){
                    
                }else{
                    XDialog.alert(this, "Vui Lòng Đăng Nhập!");
                    return;
                }
            HDDao.insert(modelHD);
            this.fillTableHD("");
            this.ClearHD();
                XDialog.alert(this, "Thêm Hóa Đơn mới thành công!");
        } catch (Exception e) {
            XDialog.alert(this, "Thêm Hóa Đơn mới thất bại!");
            e.printStackTrace();
        }
    }
    
    
    private void insertGH() {
        GioHang modelGH = getFormGH();
        try {
            if(XAuth.isLogin()){
                    
                }else{
                    XDialog.alert(this, "Vui Lòng Đăng Nhập!");
                    return;
                }
            GHDao.insert(modelGH);
            this.fillTableGH();
            this.ClearHDCT1();
                XDialog.alert(this, "Thêm Hóa Đơn mới thành công!");
        } catch (Exception e) {
            XDialog.alert(this, "Thêm Hóa Đơn mới thất bại!");
            e.printStackTrace();
        }
    }

    
    private void insertHDCT() {
        List<GioHang> list = GHDao.selectAll();
        if(list.size()==0){
            XDialog.alert(this, "Hãy Thêm Hóa Đơn Chi Tiết Vào Giỏ Hàng Trước");
            return;
        }
        
        
        if(XAuth.isLogin()){                    
        }else{
            XDialog.alert(this, "Vui Lòng Đăng Nhập!");
            return;
        }
        
        
        for(GioHang modelHD : list){
            HoaDonCT Model = getFormHDCT_GH(modelHD);
            HDCTDao.insert(Model);
        }
            XDialog.alert(this, "Thêm Hóa Đơn mới thành công!");
            this.fillTableHDCT("");
            ClearTam();
    }
    
    
    
    
/**
 * 2 bảng Sửa Dữ Liệu
 */

    private void updateHD() {
        HoaDon model = getFormHD();
        try {
            HDDao.update(model);
            this.fillTableHD("");
            ClearHD();
            XDialog.alert(this, "Cập nhật Hóa Đơn thành công!");
        } catch (Exception e) {
            XDialog.alert(this, "Cập nhật Hóa Đơn thất bại!");
            e.printStackTrace();
        }
    }

    
    private void updateHDCT() {
        HoaDonCT model = getFormHDCT();
        try {
            HDCTDao.update(model);
            this.fillTableHDCT("");
            ClearHDCT();
            XDialog.alert(this, "Cập nhật Hóa Đơn CT thành công!");
        } catch (Exception e) {
            XDialog.alert(this, "Cập nhật Hóa Đơn CT thất bại!");
            e.printStackTrace();
        }
    }

    
    private void updateGH() {
        GioHang model = getFormGH();
        try {
            GHDao.update(model);
            ClearHDCT();
            this.fillTableGH();
            XDialog.alert(this, "Cập nhật Giỏ Hàng thành công!");
        } catch (Exception e) {
            XDialog.alert(this, "Cập nhật Giỏ hàng thất bại!");
            e.printStackTrace();
        }
    }
    
    
    


/**
 * 2 bảng Xóa Dữ Liệu
 */

    private void DeleteHD() {
        if (XDialog.confirm(this, "Bạn có thực sự muốn xóa hóa đơn này không?")) {
            String manh = txtMaHD.getText();
            try {
                if(XAuth.isLogin()){
                    
                }else{
                    XDialog.alert(this, "Vui Lòng Đăng Nhập!");
                    return;
                }
                HDDao.delete(manh);
                this.fillTableHD("");
                this.ClearHD();
                XDialog.alert(this, "Xóa Hóa Đơn thành công!");
            } catch (Exception e) {
                XDialog.alert(this, "Xóa Hóa Đơn thất bại!");
                e.printStackTrace();
            }
        }
    }

    
    private void DeleteHDCT() {
        if (XDialog.confirm(this, "Bạn có thực sự muốn xóa hóa đơn CT này không?")) {
            String manh = txtMaHĐCT1.getText();
            try {
                if(XAuth.isLogin()){
                    
                }else{
                    XDialog.alert(this, "Vui Lòng Đăng Nhập!");
                    return;
                }
                HDCTDao.delete(manh);
                this.fillTableHD("");
                this.ClearHDCT();
                XDialog.alert(this, "Xóa Hóa Đơn CT thành công!");
            } catch (Exception e) {
                XDialog.alert(this, "Xóa Hóa Đơn CT thất bại!");
                e.printStackTrace();
            }
        }
    }
    
    
    private void DeleteGH() {
        if (XDialog.confirm(this, "Bạn có thực sự muốn xóa Món Hàng này không?")) {
            String manh = txtMaHĐCT1.getText();
            try {
                if(XAuth.isLogin()){
                    
                }else{
                    XDialog.alert(this, "Vui Lòng Đăng Nhập!");
                    return;
                }
                GHDao.delete(manh);
                this.fillTableGH();
                this.ClearHDCT();
                XDialog.alert(this, "Xóa Món Hàng thành công!");
            } catch (Exception e) {
                XDialog.alert(this, "Xóa thất bại!");
                e.printStackTrace();
            }
        }
    }
    
    
    
    
/**
 * 2 Bảng tìm Kiếm
 * @param keyword 
 */

    private void timkiemHD(String Key){
           this.fillTableHD(Key);
           this.ClearHD();
           this.rowHD = -1;
       }

    private void timkiemHDCt(String Key){
           this.fillTableHDCT(Key);
           this.ClearHDCT();
           this.rowHDCT = -1;
       }




/**
 * Các bảng Còn Lại 
 */
    
    void getlast(){
        txtMahoadon1.setText(listHD.get(listHD.size()-1));
    }


    void closeList(){
        lstKH.setVisible(false);
        lstSP.setVisible(false);
    }
    
    
    Boolean checkHD_SP(String MaHD, String TenSP){
        List<HoaDonCT> a = HDCTDao.searchBySP_HD(MaHD, doiTenSP_MaSP(TenSP));
        if(a.size()==0){
            return true;
        }
        XDialog.alert(this, "Đã Có Sản Phẩm Này Trong Hóa Đơn Này");
        return false;
    }
    
    
    void FillAll(){
        fillTableHD("");
        fillTableHDCT("");
        fillToListKH("");
        fillToListSP("");
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        tabHD = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtMaHD = new javax.swing.JTextField();
        txtMaNV = new javax.swing.JTextField();
        txtMaKH = new javax.swing.JTextField();
        txtNgLapHD = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLuu = new javax.swing.JButton();
        btnLamMoiHD = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstKH = new javax.swing.JList<>();
        txtTongGia = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblHoadon = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        txtTimkiem = new javax.swing.JTextField();
        btnTimkiem = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        tabHDCT = new javax.swing.JTabbedPane();
        jPanel11 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        txtMaHĐCT1 = new javax.swing.JTextField();
        txtMahoadon1 = new javax.swing.JTextField();
        txtMaSPHĐCT1 = new javax.swing.JTextField();
        txtSoluongSPHĐ1 = new javax.swing.JTextField();
        txtGiabanSPHĐ1 = new javax.swing.JTextField();
        btnThemTam = new javax.swing.JButton();
        btnXoa1 = new javax.swing.JButton();
        btnSuaTam = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblTam = new javax.swing.JTable();
        btnLuuHDCT = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        lstSP = new javax.swing.JList<>();
        btnLamMoiTam = new javax.swing.JButton();
        btnXoaTam = new javax.swing.JButton();
        btnLuu2 = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblHoadonchitiet = new javax.swing.JTable();
        btnTimkiem2 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        txtSearchSP = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(121, 108, 108));
        jPanel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel3MouseClicked(evt);
            }
        });

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel5MouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jPanel5MousePressed(evt);
            }
        });

        tabHD.setBackground(new java.awt.Color(255, 255, 255));
        tabHD.setForeground(new java.awt.Color(0, 0, 204));
        tabHD.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabHDMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tabHDMousePressed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1MouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jPanel1MousePressed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 204));
        jLabel1.setText("Mã hóa đơn");
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel1MousePressed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 204));
        jLabel2.setText("SDT Khách Hàng");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 204));
        jLabel3.setText("Ngày lập hóa đơn");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel3MousePressed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 204));
        jLabel4.setText("Người Tạo HD");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel4MousePressed(evt);
            }
        });

        txtMaNV.setEditable(false);
        txtMaNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaNVActionPerformed(evt);
            }
        });

        txtMaKH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtMaKHMouseClicked(evt);
            }
        });
        txtMaKH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaKHActionPerformed(evt);
            }
        });
        txtMaKH.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtMaKHKeyPressed(evt);
            }
        });

        txtNgLapHD.setEditable(false);

        btnThem.setBackground(new java.awt.Color(102, 102, 102));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm ");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnXoa.setBackground(new java.awt.Color(102, 102, 102));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnLuu.setBackground(new java.awt.Color(102, 102, 102));
        btnLuu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu.setText("Lưu");
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

        btnLamMoiHD.setBackground(new java.awt.Color(102, 102, 102));
        btnLamMoiHD.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLamMoiHD.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoiHD.setText("Làm Mới");
        btnLamMoiHD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiHDActionPerformed(evt);
            }
        });

        lstKH.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lstKH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lstKHMouseClicked(evt);
            }
        });
        lstKH.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                lstKHKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(lstKH);

        txtTongGia.setEditable(false);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 204));
        jLabel8.setText("Tổng Giá");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel8MousePressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(btnThem)
                .addGap(61, 61, 61)
                .addComponent(btnXoa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                .addComponent(btnLuu)
                .addGap(57, 57, 57)
                .addComponent(btnLamMoiHD)
                .addGap(35, 35, 35))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtTongGia)
                    .addComponent(txtNgLapHD, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                    .addComponent(txtMaKH)
                    .addComponent(txtMaNV, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtMaHD, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1)
                .addGap(12, 12, 12))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtMaHD, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMaKH, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNgLapHD, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(txtTongGia, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoiHD, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(143, 143, 143))
        );

        tabHD.addTab("Hóa Đơn", jPanel1);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        tblHoadon.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tblHoadon.setForeground(new java.awt.Color(0, 102, 102));
        tblHoadon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã hoá đơn", "SDT Khách Hàng", "Ngày lập", "Người Tạo HD", "Giá Tổng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHoadon.setSelectionBackground(new java.awt.Color(0, 102, 102));
        tblHoadon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblHoadonMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblHoadon);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 204));
        jLabel6.setText("Mã hóa đơn");

        btnTimkiem.setBackground(new java.awt.Color(102, 102, 102));
        btnTimkiem.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTimkiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimkiem.setText("Tìm kiếm");
        btnTimkiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimkiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtTimkiem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTimkiem)
                .addGap(43, 43, 43))
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 562, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimkiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimkiem)
                    .addComponent(jLabel6))
                .addGap(15, 15, 15)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE))
        );

        tabHD.addTab("Bảng Hóa Đơn", jPanel7);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 204));
        jLabel7.setText("Quản Lý Hóa Đơn");

        jPanel2.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 264, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 11, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHD)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(2, 2, 2)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tabHD, javax.swing.GroupLayout.PREFERRED_SIZE, 579, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 16, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        tabHDCT.setBackground(new java.awt.Color(255, 255, 255));
        tabHDCT.setForeground(new java.awt.Color(0, 0, 204));
        tabHDCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tabHDCTMousePressed(evt);
            }
        });

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel11MouseReleased(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("Mã HĐCT/STT");
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel14MousePressed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel15.setText("Mã hóa đơn");
        jLabel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel15MousePressed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setText("Tên Sản Phẩm");
        jLabel16.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel16MousePressed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setText("Số lượng Sản Phẩm");
        jLabel17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel17MousePressed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel18.setText("Giá bán Sản Phẩm");
        jLabel18.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel18MousePressed(evt);
            }
        });

        txtMaHĐCT1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtMaHĐCT1MousePressed(evt);
            }
        });

        txtMahoadon1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtMahoadon1MousePressed(evt);
            }
        });
        txtMahoadon1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMahoadon1ActionPerformed(evt);
            }
        });

        txtMaSPHĐCT1.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                txtMaSPHĐCT1ComponentAdded(evt);
            }
        });
        txtMaSPHĐCT1.addHierarchyListener(new java.awt.event.HierarchyListener() {
            public void hierarchyChanged(java.awt.event.HierarchyEvent evt) {
                txtMaSPHĐCT1HierarchyChanged(evt);
            }
        });
        txtMaSPHĐCT1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                txtMaSPHĐCT1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        txtMaSPHĐCT1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtMaSPHĐCT1MouseClicked(evt);
            }
        });
        txtMaSPHĐCT1.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                txtMaSPHĐCT1InputMethodTextChanged(evt);
            }
        });
        txtMaSPHĐCT1.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtMaSPHĐCT1PropertyChange(evt);
            }
        });
        txtMaSPHĐCT1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtMaSPHĐCT1KeyPressed(evt);
            }
        });
        txtMaSPHĐCT1.addVetoableChangeListener(new java.beans.VetoableChangeListener() {
            public void vetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {
                txtMaSPHĐCT1VetoableChange(evt);
            }
        });

        txtSoluongSPHĐ1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtSoluongSPHĐ1MousePressed(evt);
            }
        });

        txtGiabanSPHĐ1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtGiabanSPHĐ1MousePressed(evt);
            }
        });

        btnThemTam.setBackground(new java.awt.Color(102, 102, 102));
        btnThemTam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThemTam.setForeground(new java.awt.Color(255, 255, 255));
        btnThemTam.setText("Lưu Vào Giỏ Hàng");
        btnThemTam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemTamActionPerformed(evt);
            }
        });

        btnXoa1.setBackground(new java.awt.Color(102, 102, 102));
        btnXoa1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXoa1.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa1.setText("Xóa HDCT");
        btnXoa1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoa1ActionPerformed(evt);
            }
        });

        btnSuaTam.setBackground(new java.awt.Color(102, 102, 102));
        btnSuaTam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSuaTam.setForeground(new java.awt.Color(255, 255, 255));
        btnSuaTam.setText("Sửa Trong Bảng GH");
        btnSuaTam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnSuaTamMousePressed(evt);
            }
        });
        btnSuaTam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaTamActionPerformed(evt);
            }
        });

        btnLamMoi.setBackground(new java.awt.Color(102, 102, 102));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setText("Làm Mới Text");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        tblTam.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã HD", "Tên SP", "Số Lượng SP", "Giá SP"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTamMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblTamMousePressed(evt);
            }
        });
        jScrollPane4.setViewportView(tblTam);

        btnLuuHDCT.setBackground(new java.awt.Color(102, 102, 102));
        btnLuuHDCT.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuuHDCT.setForeground(new java.awt.Color(255, 255, 255));
        btnLuuHDCT.setText("Thêm Từ GH Vào HDCT");
        btnLuuHDCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnLuuHDCTMousePressed(evt);
            }
        });
        btnLuuHDCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuHDCTActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(0, 0, 204));
        jLabel20.setText("Giỏ hàng");
        jLabel20.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel20MousePressed(evt);
            }
        });

        lstSP.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Bảo Trì +1" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lstSP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lstSPMousePressed(evt);
            }
        });
        jScrollPane5.setViewportView(lstSP);

        btnLamMoiTam.setBackground(new java.awt.Color(102, 102, 102));
        btnLamMoiTam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLamMoiTam.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoiTam.setText("Làm Mới Bảng GH");
        btnLamMoiTam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiTamActionPerformed(evt);
            }
        });

        btnXoaTam.setBackground(new java.awt.Color(102, 102, 102));
        btnXoaTam.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXoaTam.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaTam.setText("Xóa Trong Bảng GH");
        btnXoaTam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnXoaTamMousePressed(evt);
            }
        });
        btnXoaTam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaTamActionPerformed(evt);
            }
        });

        btnLuu2.setBackground(new java.awt.Color(102, 102, 102));
        btnLuu2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu2.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu2.setText("Sửa HDCT");
        btnLuu2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuu2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(btnThemTam)
                                .addGap(45, 45, 45)
                                .addComponent(btnXoaTam)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                                .addComponent(btnSuaTam)
                                .addGap(36, 36, 36)
                                .addComponent(btnLamMoiTam))
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(37, 37, 37)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtMahoadon1)
                                    .addComponent(txtMaSPHĐCT1)
                                    .addComponent(txtSoluongSPHĐ1)
                                    .addComponent(txtGiabanSPHĐ1)
                                    .addComponent(txtMaHĐCT1))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(16, 16, 16))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(btnLuuHDCT)
                .addGap(79, 79, 79)
                .addComponent(btnXoa1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLuu2)
                .addGap(63, 63, 63)
                .addComponent(btnLamMoi)
                .addGap(41, 41, 41))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMaHĐCT1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMahoadon1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15))
                        .addGap(16, 16, 16)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16)
                            .addComponent(txtMaSPHĐCT1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtSoluongSPHĐ1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtGiabanSPHĐ1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSuaTam, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoiTam, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoaTam, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThemTam, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLuuHDCT, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoa1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLuu2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21))
        );

        tabHDCT.addTab("Hóa Đơn Chi Tiết", jPanel11);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        tblHoadonchitiet.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblHoadonchitiet.setForeground(new java.awt.Color(0, 102, 102));
        tblHoadonchitiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã HĐCT", "Mã hóa đơn", "Tên Sản Phẩm", "Số lượng Sản Phẩm", "Giá bán Sản Phẩm"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHoadonchitiet.setSelectionBackground(new java.awt.Color(0, 102, 102));
        tblHoadonchitiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblHoadonchitietMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblHoadonchitiet);

        btnTimkiem2.setBackground(new java.awt.Color(102, 102, 102));
        btnTimkiem2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTimkiem2.setForeground(new java.awt.Color(255, 255, 255));
        btnTimkiem2.setText("Tìm kiếm");
        btnTimkiem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimkiem2ActionPerformed(evt);
            }
        });

        jLabel19.setText("Mã Hóa Đơn Chi Tiết");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 782, Short.MAX_VALUE)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel19)
                .addGap(18, 18, 18)
                .addComponent(txtSearchSP)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTimkiem2, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTimkiem2)
                    .addComponent(jLabel19)
                    .addComponent(txtSearchSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(71, 71, 71))
        );

        tabHDCT.addTab("Bảng Hóa Đơn Chi Tiết", jPanel13);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHDCT)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHDCT, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaNVActionPerformed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_txtMaNVActionPerformed

    private void txtMaKHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMaKHMouseClicked
        // TODO add your handling code here:
        lstKH.setVisible(true);
        if(evt.getClickCount() == 2){
            txtMaKH.setText("");
            fillToListKH("");
        }
    }//GEN-LAST:event_txtMaKHMouseClicked

    private void txtMaKHKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaKHKeyPressed
        // TODO add your handling code here:
        lstKH.setVisible(true);
        String MaKH = txtMaKH.getText().trim();
        fillToListKH(MaKH);
    }//GEN-LAST:event_txtMaKHKeyPressed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkob(listKH, txtMaKH)){
            insertHD();
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkNullText(txtMaHD)){
            if(XValidate.checkob(listHD, txtMaHD)){
                DeleteHD();
            }
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkNullText(txtMaHD)){
            if(XValidate.checkob(listHD, txtMaHD)){
                updateHD();
            }
        }
    }//GEN-LAST:event_btnLuuActionPerformed

    private void btnLamMoiHDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiHDActionPerformed
        // TODO add your handling code here:
        closeList();
        ClearHD();
    }//GEN-LAST:event_btnLamMoiHDActionPerformed

    private void lstKHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lstKHMouseClicked
        // TODO add your handling code here:
        String a = lstKH.getSelectedValue().toString().trim();
        SetFormListKH(a);
    }//GEN-LAST:event_lstKHMouseClicked

    private void lstKHKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_lstKHKeyPressed
        // TODO add your handling code here:

    }//GEN-LAST:event_lstKHKeyPressed

    private void jPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseClicked
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jPanel1MouseClicked

    private void tblHoadonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblHoadonMouseClicked
        // TODO add your handling code here:
        this.rowHD = tblHoadon.rowAtPoint(evt.getPoint());
        editHD();
    }//GEN-LAST:event_tblHoadonMouseClicked

    private void btnTimkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimkiemActionPerformed
        // TODO add your handling code here:
        closeList();
        String a = txtTimkiem.getText();
        timkiemHD(a);
    }//GEN-LAST:event_btnTimkiemActionPerformed

    private void tabHDMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabHDMouseClicked
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_tabHDMouseClicked

    private void jPanel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseClicked
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jPanel5MouseClicked

    private void txtMahoadon1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMahoadon1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMahoadon1ActionPerformed

    private void txtMaSPHĐCT1ComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1ComponentAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPHĐCT1ComponentAdded

    private void txtMaSPHĐCT1HierarchyChanged(java.awt.event.HierarchyEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1HierarchyChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPHĐCT1HierarchyChanged

    private void txtMaSPHĐCT1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1AncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPHĐCT1AncestorAdded

    private void txtMaSPHĐCT1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1MouseClicked
        // TODO add your handling code here:
        lstSP.setVisible(true);
        if(evt.getClickCount() == 2){
            txtMaSPHĐCT1.setText("");
            fillToListSP("");
        }
    }//GEN-LAST:event_txtMaSPHĐCT1MouseClicked

    private void txtMaSPHĐCT1InputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1InputMethodTextChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPHĐCT1InputMethodTextChanged

    private void txtMaSPHĐCT1PropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1PropertyChange
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPHĐCT1PropertyChange

    private void txtMaSPHĐCT1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaSPHĐCT1KeyPressed
        // TODO add your handling code here:
        lstSP.setVisible(true);
        String MaSP = txtMaSPHĐCT1.getText().trim();
        fillToListSP(MaSP);
    }//GEN-LAST:event_txtMaSPHĐCT1KeyPressed

    private void txtMaSPHĐCT1VetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_txtMaSPHĐCT1VetoableChange
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPHĐCT1VetoableChange

    private void btnThemTamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemTamActionPerformed
        // TODO add your handling code here:
        closeList();
        FillAll();
        if(XValidate.checkNullText(txtMahoadon1)){
            if(XValidate.checkNullText(txtMaSPHĐCT1)){
                if(XValidate.checkNullText(txtSoluongSPHĐ1)){
                    if(XValidate.checkNullText(txtGiabanSPHĐ1)){
                        if(XValidate.checkob(listHD, txtMaHD)){
                            if(XValidate.checkob(listSP, txtMaSPHĐCT1)){
                                if(checkHD_SP(txtMahoadon1.getText(), txtMaSPHĐCT1.getText())){
                                    insertGH();
                                }
                            }
                        }
                    }
                }
            }
        }
    }//GEN-LAST:event_btnThemTamActionPerformed

    private void btnXoa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoa1ActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkNullText(txtGiabanSPHĐ1)){
            if(XValidate.checkob(listHDCT, txtMaHĐCT1)){
                DeleteHDCT();
            }
        }
    }//GEN-LAST:event_btnXoa1ActionPerformed

    private void btnSuaTamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaTamActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkNullText(txtGiabanSPHĐ1)){
            if(XValidate.checkob(listGH, txtMaHĐCT1)){
                updateGH();
            }
        }
    }//GEN-LAST:event_btnSuaTamActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        // TODO add your handling code here:
        closeList();
        ClearHDCT();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void tblTamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTamMouseClicked
        // TODO add your handling code here:
        closeList();
        this.rowTam = tblTam.rowAtPoint(evt.getPoint());
        editGH();
    }//GEN-LAST:event_tblTamMouseClicked

    private void btnLuuHDCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuHDCTActionPerformed
        // TODO add your handling code here:
        closeList();
        insertHDCT();
    }//GEN-LAST:event_btnLuuHDCTActionPerformed

    private void lstSPMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lstSPMousePressed
        // TODO add your handling code here:
        String a = lstSP.getSelectedValue().toString();
        SetFormListSP(a);
    }//GEN-LAST:event_lstSPMousePressed

    private void btnLamMoiTamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiTamActionPerformed
        // TODO add your handling code here:
        closeList();
        ClearTam();
    }//GEN-LAST:event_btnLamMoiTamActionPerformed

    private void btnXoaTamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaTamActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkNullText(txtMaHĐCT1)){
            if(XValidate.checkob(listGH, txtMaHĐCT1)){
                DeleteGH();
            }
        }
    }//GEN-LAST:event_btnXoaTamActionPerformed

    private void btnLuu2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuu2ActionPerformed
        // TODO add your handling code here:
        closeList();
        if(XValidate.checkNullText(txtGiabanSPHĐ1)){
            if(XValidate.checkob(listHDCT, txtMaHĐCT1)){
                updateHDCT();
            }
        }
    }//GEN-LAST:event_btnLuu2ActionPerformed

    private void tblHoadonchitietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblHoadonchitietMouseClicked
        // TODO add your handling code here:
        this.rowHDCT = tblHoadonchitiet.rowAtPoint(evt.getPoint());
        editHDCT();
    }//GEN-LAST:event_tblHoadonchitietMouseClicked

    private void btnTimkiem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimkiem2ActionPerformed
        // TODO add your handling code here:
        closeList();
        String a = txtSearchSP.getText();
        timkiemHDCt(a);
    }//GEN-LAST:event_btnTimkiem2ActionPerformed

    private void jPanel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseClicked
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jPanel3MouseClicked

    private void jPanel1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jPanel1MousePressed

    private void jPanel5MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jPanel5MousePressed

    private void tabHDMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabHDMousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_tabHDMousePressed

    private void jLabel1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel1MousePressed

    private void jLabel3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MousePressed
        // TODO add your handling code here:
        closeList();
        getlast();
    }//GEN-LAST:event_jLabel3MousePressed

    private void jLabel4MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel4MousePressed

    private void tabHDCTMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabHDCTMousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_tabHDCTMousePressed

    private void jLabel14MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel14MousePressed

    private void jLabel15MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel15MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel15MousePressed

    private void jLabel16MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel16MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel16MousePressed

    private void jLabel17MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel17MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel17MousePressed

    private void jLabel18MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel18MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel18MousePressed

    private void txtMaHĐCT1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMaHĐCT1MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_txtMaHĐCT1MousePressed

    private void txtMahoadon1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtMahoadon1MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_txtMahoadon1MousePressed

    private void txtSoluongSPHĐ1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtSoluongSPHĐ1MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_txtSoluongSPHĐ1MousePressed

    private void txtGiabanSPHĐ1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtGiabanSPHĐ1MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_txtGiabanSPHĐ1MousePressed

    private void jLabel20MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel20MousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jLabel20MousePressed

    private void jPanel11MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel11MouseReleased
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_jPanel11MouseReleased

    private void tblTamMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTamMousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_tblTamMousePressed

    private void btnLuuHDCTMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLuuHDCTMousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_btnLuuHDCTMousePressed

    private void btnXoaTamMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnXoaTamMousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_btnXoaTamMousePressed

    private void btnSuaTamMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSuaTamMousePressed
        // TODO add your handling code here:
        closeList();
    }//GEN-LAST:event_btnSuaTamMousePressed

    private void jLabel8MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel8MousePressed

    private void txtMaKHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaKHActionPerformed
        // TODO add your handling code here:
        
        
    }//GEN-LAST:event_txtMaKHActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(HoaDonJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HoaDonJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HoaDonJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HoaDonJframe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HoaDonJframe().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnLamMoiHD;
    private javax.swing.JButton btnLamMoiTam;
    private javax.swing.JButton btnLuu;
    private javax.swing.JButton btnLuu2;
    private javax.swing.JButton btnLuuHDCT;
    private javax.swing.JButton btnSuaTam;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnThemTam;
    private javax.swing.JButton btnTimkiem;
    private javax.swing.JButton btnTimkiem2;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXoa1;
    private javax.swing.JButton btnXoaTam;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JList<String> lstKH;
    private javax.swing.JList<String> lstSP;
    private javax.swing.JTabbedPane tabHD;
    private javax.swing.JTabbedPane tabHDCT;
    private javax.swing.JTable tblHoadon;
    private javax.swing.JTable tblHoadonchitiet;
    private javax.swing.JTable tblTam;
    private javax.swing.JTextField txtGiabanSPHĐ1;
    private javax.swing.JTextField txtMaHD;
    private javax.swing.JTextField txtMaHĐCT1;
    private javax.swing.JTextField txtMaKH;
    private javax.swing.JTextField txtMaNV;
    private javax.swing.JTextField txtMaSPHĐCT1;
    private javax.swing.JTextField txtMahoadon1;
    private javax.swing.JTextField txtNgLapHD;
    private javax.swing.JTextField txtSearchSP;
    private javax.swing.JTextField txtSoluongSPHĐ1;
    private javax.swing.JTextField txtTimkiem;
    private javax.swing.JTextField txtTongGia;
    // End of variables declaration//GEN-END:variables
}

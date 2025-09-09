/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.KhachHangTK;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author skaha
 */
public class KhachHangTKDAO {
    private final String SELECT_ALL = "select * from v_khachhang;";
    
    public List<KhachHangTK> selectAll() {
        List<KhachHangTK> list = new ArrayList<>();
        try {
            ResultSet rs = XJDBC.query(SELECT_ALL);
            while (rs.next()) {
                KhachHangTK khachHang = new KhachHangTK(
                        rs.getString("makh"),
                        rs.getString("tenkh"),
                        rs.getInt("sohoadon")
                );
                list.add(khachHang);
            }
            rs.getStatement().getConnection().close();
        } catch (SQLException ex) {
            ex.printStackTrace(); // In lỗi ra để kiểm tra
            throw new RuntimeException(ex);
        }
        return list;
    }
}

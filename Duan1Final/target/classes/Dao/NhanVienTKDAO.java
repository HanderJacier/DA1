/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.NhanVienTK;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author skaha
 */
public class NhanVienTKDAO {
    private final String SELECT_ALL = "select * from v_nhanvien;";
    
    public List<NhanVienTK> selectAll() {
        List<NhanVienTK> list = new ArrayList<>();
        try {
            ResultSet rs = XJDBC.query(SELECT_ALL);
            while (rs.next()) {
                NhanVienTK nhanvientk = new NhanVienTK(
                        rs.getString("manv"),
                        rs.getString("tennv"),
                        rs.getInt("nam"),
                        rs.getInt("thang"),
                        rs.getInt("sohoadon")
                );
                list.add(nhanvientk);
            }
            rs.getStatement().getConnection().close();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
}

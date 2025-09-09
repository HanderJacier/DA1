
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.DoanhThu;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author skaha
 */

public class DoanhThuDAO{
    private final String SELECT_ALL = "select * from v_doanhthu;";
    
    public List<DoanhThu> selectAll() {
        List<DoanhThu> list = new ArrayList<>();
        try {
            ResultSet rs = XJDBC.query(SELECT_ALL);
            while (rs.next()) {
                DoanhThu doanhThu = new DoanhThu(
                        rs.getString("masp"),
                        rs.getString("tensp"),
                        rs.getInt("soluong"),
                        rs.getInt("daban"),
                        rs.getInt("conlai"),
                        rs.getDouble("tongthunhap")
                );
                list.add(doanhThu);
            }
            rs.getStatement().getConnection().close();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
}


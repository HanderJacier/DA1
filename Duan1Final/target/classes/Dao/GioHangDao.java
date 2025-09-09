/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.GioHang;
import Model.HoaDonCT;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Hander
 */
public class GioHangDao extends EduSysDao<GioHang, String>{
    final String INSERT_HDCT = "{call ThemGioHang (?, ?, ?,?)}";
    final String UPDATE_HDCT = "{call SuaGioHang (?, ?, ?, ?, ?)}";
    final String DELETE_HDCT = "{call XoaGioHang (?)}";
    final String SELECT_ALL_HDCT = "Select * from GioHang";
    final String SELECT_BY_ID = "Select * from GioHang where ID = ?";
    final String Clear = "TRUNCATE TABLE GioHang";
    

    @Override
    public void insert(GioHang entity) {
        try {
            XJDBC.update(INSERT_HDCT,
                entity.getMahd(),
                entity.getMasp(),
                entity.getSoluongsp(),
                entity.getGiabansp()
            );
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(GioHang entity) {
        try {
            XJDBC.update(UPDATE_HDCT,
                entity.getID(),
                entity.getMahd(),
                entity.getMasp(),
                entity.getSoluongsp(),
                entity.getGiabansp()
            );
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String mahdct) {
        XJDBC.update(DELETE_HDCT, mahdct);
    }

    @Override
    public List<GioHang> selectAll() {
        return selectBySql(SELECT_ALL_HDCT);
    }

   @Override
    protected List<GioHang> selectBySql(String sql, Object... args) {
        List<GioHang> list = new ArrayList<>();
        try {
            ResultSet rs = XJDBC.query(sql, args);
            while (rs.next()) {
                GioHang entity = new GioHang(
                    rs.getString("id"),
                    rs.getString("mahd"),
                    rs.getString("masp"),
                    rs.getInt("soluongsp"),
                    rs.getDouble("giabansp")
                );
                list.add(entity);
            }
            rs.getStatement().getConnection().close();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    } 

    @Override
    public GioHang selectById(String mahdct) {
        List<GioHang> list = selectBySql(SELECT_BY_ID, mahdct);
        return list.isEmpty() ? null : list.get(0);
    }

    public void clear() {
        XJDBC.update(Clear);
    }
}

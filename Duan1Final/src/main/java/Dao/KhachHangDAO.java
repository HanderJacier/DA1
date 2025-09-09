/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.KhachHang;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Vũ Duy
 */
public class KhachHangDAO extends EduSysDao<KhachHang, String>{

    final String INSERT_SQL = "insert into khachhang (tenkh, sdtkh, emailkh) values (?, ?, ?)";
    final String UPDATE_SQL = "update khachhang set tenkh=?, sdtkh=?, emailkh=? where makh=?";
    final String DELETE_SQL = "delete from khachhang where makh=?";
    final String SELECT_ALL_SQL = "select * from khachhang";
    final String SELECT_BY_ID_SQL =  "select * from khachhang where makh=?";
    public static final String SELECT_BY_SDT = "SELECT * FROM khachhang WHERE sdtkh like ?";
    
    @Override
    public void insert(KhachHang entity) {
        XJDBC.update(INSERT_SQL, entity.getTenKH(), entity.getSdtKH(), entity.getEmailKH());
    }

    @Override
    public void update(KhachHang entity) {
         XJDBC.update(UPDATE_SQL, entity.getTenKH(), entity.getSdtKH(), entity.getEmailKH(), entity.getMaKH());
    }

    @Override
    public void delete(String id) {
        XJDBC.update(DELETE_SQL, id);  
    }

    @Override
    public KhachHang selectById(String id) {
        List<KhachHang> list = selectBySql(SELECT_BY_ID_SQL, id);
        if(list.isEmpty()){
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<KhachHang> selectAll() {
        return selectBySql(SELECT_ALL_SQL);
    }

    @Override
    protected List<KhachHang> selectBySql(String sql, Object... args) {
        List<KhachHang> list = new ArrayList<>();
        try {
            ResultSet rs = null;
            try {
                rs = XJDBC.query(sql, args);
                while (rs.next()) {
                    KhachHang entity = new KhachHang();
                    entity.setMaKH(rs.getString("makh"));
                    entity.setTenKH(rs.getString("tenkh"));
                    entity.setSdtKH(rs.getString("sdtkh"));
                    entity.setEmailKH(rs.getString("emailkh"));
                    list.add(entity);
                }
            } finally {
                rs.getStatement().getConnection().close();
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
    
    public List<KhachHang> selectByKeyword(String key) {
        return this.selectBySql(SELECT_BY_SDT, "%" + key + "%");
    }
    
    public KhachHang selectBySDT(String id) {
        List<KhachHang> list = selectBySql(SELECT_BY_SDT, "%" + id + "%");
        if(list.isEmpty()){
            return null;
        }
        return list.get(0);
    }
}

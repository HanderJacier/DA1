/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.NhanVien;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Vũ Duy
 */
public class NhanVienDAO extends EduSysDao<NhanVien, String> {

    private static final String INSERT_SQL = "EXEC ThemNhanVien  ?, ?, ?, ?, ?";
    private static final String UPDATE_SQL = "EXEC SuaNhanVien ?, ?, ?, ?, ?,?";
    private static final String DELETE_SQL = "EXEC XoaNhanVien ?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM NhanVien";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM NhanVien WHERE manv = ?";
    private static final String SELECT_BY_Email_SQL = "SELECT * FROM NhanVien WHERE email = ?";
    
    @Override
    public void insert(NhanVien entity) {
        XJDBC.update(INSERT_SQL, 
            entity.getTenNV(), 
            entity.getSdtNV(), 
            entity.getDiaChiNV(),
            entity.getEmailNV(), 
            entity.getCccdNV());
    }

    @Override
    
    public void update(NhanVien entity) {
        XJDBC.update(UPDATE_SQL, 
            entity.getMaNV(),
            entity.getTenNV(), 
            entity.getSdtNV(),
            entity.getDiaChiNV(),
            entity.getEmailNV(), 
            entity.getCccdNV());
}

    @Override
    public void delete(String id) {
        XJDBC.update(DELETE_SQL, id);
    }

    @Override
    public List<NhanVien> selectAll() {
        return selectBySql(SELECT_ALL_SQL);
    }
    
    @Override
    public NhanVien selectById(String id) {
        List<NhanVien> list = selectBySql(SELECT_BY_ID_SQL, id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    protected List<NhanVien> selectBySql(String sql, Object... args) {
        List<NhanVien> list = new ArrayList<>();
        ResultSet rs = null;
        try {
            rs = XJDBC.query(sql, args);
            while (rs.next()) {
                NhanVien entity = new NhanVien();
                entity.setMaNV(rs.getString("manv"));
                entity.setTenNV(rs.getString("tennv"));
                entity.setSdtNV(rs.getString("sdtnv"));
                entity.setEmailNV(rs.getString("emailnv"));
                entity.setCccdNV(rs.getString("cccdnv"));
                entity.setDiaChiNV(rs.getString("diachinv"));
                list.add(entity);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new RuntimeException(ex);
        } finally {
            if (rs != null) {
                try {
                    rs.getStatement().getConnection().close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    throw new RuntimeException(ex);
                }
            }
        }
        return list;
    }
    
    
    public NhanVien selectByEmail(String id) {
        List<NhanVien> list = selectBySql(SELECT_BY_Email_SQL, id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}


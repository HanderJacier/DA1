/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.TaiKhoan;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Gygabyte
 */
public class TaiKhoanDao extends EduSysDao<TaiKhoan, String>{
    public static ResultSet rs = null; // Trả về kết quả truy vấn
    public static String INSERT_SQL = "INSERT INTO TaiKhoan (matk,mktk,vaitrotk, manv) VALUES (?,?,?,?)";
    public static String UPDATE_SQL = "UPDATE TaiKhoan SET mktk=?,vaitrotk=?,manv=? WHERE matk=?";
    public static String DELETE_SQL = "DELETE FROM TaiKhoan WHERE matk=?";
    public static String SELECT_ALL_SQL = "SELECT * FROM TaiKhoan";
    public static String SELECT_BY_ID_SQL = "SELECT * FROM TaiKhoan WHERE matk=?";
    public static String SELECT_BY_MaNV_SQL = "SELECT * FROM TaiKhoan WHERE manv=?";
    public static String UPDATE_HinhTK_SQL = "UPDATE TaiKhoan SET mktk=?,vaitrotk=?,manv=?, hinhtk = ?WHERE matk=?";
   
   
    public void insert(TaiKhoan entity) {
        XJDBC.update(INSERT_SQL,
                entity.getMatk(),
                entity.getMktk(),
                entity.isVaitrotk(),
                entity.getManv());
    }

    public void update(TaiKhoan entity) {
        XJDBC.update(UPDATE_SQL,
                entity.getMktk(),
                entity.isVaitrotk(),
                entity.getManv(),
                entity.getMatk());
    }

    public void delete(String key) {
        XJDBC.update(DELETE_SQL, key);
    }

    public List<TaiKhoan> selectAll() {
        return selectBySql(SELECT_ALL_SQL);
    }

    @Override
    public TaiKhoan selectById(String id) {
        List<TaiKhoan> list = selectBySql(SELECT_BY_ID_SQL, id);
        if(list.isEmpty()){
            return null;
        }
        return list.get(0);
    }

    @Override
    protected List<TaiKhoan> selectBySql(String sql, Object... args) {
        List<TaiKhoan> list = new ArrayList<>();
        try {
            rs = XJDBC.query(sql, args);
            while (rs.next()) {
                TaiKhoan entity = new TaiKhoan();
                entity.setMatk(rs.getString("matk"));
                entity.setMktk(rs.getString("mktk"));
                entity.setVaitrotk(rs.getBoolean("vaitrotk"));
                entity.setManv(rs.getString("manv"));
                entity.setHinhtk(rs.getString("hinhtk"));
                list.add(entity);
            }
            return list;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public TaiKhoan selectByManv(String id) {
        List<TaiKhoan> list = selectBySql(SELECT_BY_MaNV_SQL, id);
        if(list.isEmpty()){
            return null;
        }
        return list.get(0);
    }
    
    public void updateHinh(TaiKhoan entity) {
        XJDBC.update(UPDATE_HinhTK_SQL,
                entity.getMktk(),
                entity.isVaitrotk(),
                entity.getManv(),
                entity.getHinhtk(),
                entity.getMatk());
    }
}


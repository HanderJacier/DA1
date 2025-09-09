/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Dao.EduSysDao;
import Model.SanPham;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 1
 */
public class SanPhamDao extends EduSysDao<SanPham, String> {
    public static ResultSet rs = null;
    public static final String INSERT_SQL = "INSERT INTO SanPham (tensp, soluongsp,giabansp, hinhsp) VALUES (?, ?, ?, ?)";
    public static final String UPDATE_SQL = "UPDATE SanPham SET tensp=?, soluongsp=?, giabansp=?, hinhsp=? WHERE masp=?";
    public static final String DELETE_SQL = "DELETE FROM SanPham WHERE masp=?";
    public static final String SELECT_ALL_SQL = "SELECT * FROM SanPham";
    public static final String SELECT_BY_ID_SQL = "SELECT * FROM SanPham WHERE masp=?";
    public static final String SELECT_BY_TenSP = "SELECT * FROM SanPham WHERE tensp like ?";

    public void insert(SanPham entity) {
        XJDBC.update(INSERT_SQL,
                entity.getTensp(),
                entity.getSoluongsp(),
                entity.getGiabansp(),
                entity.getHinhsp());
    }

    public void update(SanPham entity) {
        XJDBC.update(UPDATE_SQL,
                entity.getTensp(),
                entity.getSoluongsp(),
                entity.getGiabansp(),
                entity.getHinhsp(),
                entity.getMasp());
    }

    public void delete(String key) {
        XJDBC.update(DELETE_SQL, key);
    }

    public List<SanPham> selectAll() {
        return selectBySql(SELECT_ALL_SQL);
    }

    @Override
    public SanPham selectById(String id) {
        List<SanPham> list = selectBySql(SELECT_BY_ID_SQL, id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    protected List<SanPham> selectBySql(String sql, Object... args) {
        List<SanPham> list = new ArrayList<>();
        try {
            rs = XJDBC.query(sql, args);
            while (rs.next()) {
                SanPham entity = new SanPham();
                entity.setMasp(rs.getString("masp"));
                entity.setTensp(rs.getString("tensp"));
                entity.setSoluongsp(rs.getInt("soluongsp"));
                entity.setGiabansp(rs.getDouble("giabansp"));
                entity.setHinhsp(rs.getString("hinhsp"));
                list.add(entity);
            }
            return list;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
     
     public SanPham selectByTenSP(String id) {
        List<SanPham> list = selectBySql(SELECT_BY_TenSP, "%" + id + "%");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
    
    public List<SanPham> selectByKeyword(String key) {
        return this.selectBySql(SELECT_BY_TenSP, "%" + key + "%");
    }
}

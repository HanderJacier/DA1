/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import static Dao.HoaDonDAO.SELECT_BY_KEYWORD_SQL;
import Model.HoaDon;
import Model.HoaDonCT;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author skaha
 */

public class HoaDonCTDAO extends Dao.EduSysDao<HoaDonCT, String> {
    final String INSERT_HDCT = "{call ThemHoaDonCT (?, ?, ?)}";
    final String UPDATE_HDCT = "{call SuaHoaDonCT (?, ?, ?, ?)}";
    final String DELETE_HDCT = "{call XoaHoaDonCT (?)}";
    final String SELECT_ALL_HDCT = "Select * from HoaDonCT";
    final String SELECT_BY_ID = "Select * from HoaDonCT where mahdct = ?";
    final String SELECT_BY_MaHD = "Select * from HoaDonCT where mahd = ?";

    @Override
    public void insert(HoaDonCT entity) {
        try {
            XJDBC.update(INSERT_HDCT,
                entity.getMahd(),
                entity.getMasphdct(),
                entity.getSoluongsphd()
            );
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(HoaDonCT entity) {
        try {
            XJDBC.update(UPDATE_HDCT,
                entity.getMahdct(),
                entity.getMahd(),
                entity.getMasphdct(),
                entity.getSoluongsphd()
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
    public List<HoaDonCT> selectAll() {
        return selectBySql(SELECT_ALL_HDCT);
    }

    @Override
    public HoaDonCT selectById(String mahdct) {
        List<HoaDonCT> list = selectBySql(SELECT_BY_ID, mahdct);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    protected List<HoaDonCT> selectBySql(String sql, Object... args) {
        List<HoaDonCT> list = new ArrayList<>();
        try {
            ResultSet rs = XJDBC.query(sql, args);
            while (rs.next()) {
                HoaDonCT entity = new HoaDonCT(
                    rs.getString("mahdct"),
                    rs.getString("mahd"),
                    rs.getString("masphdct"),
                    rs.getInt("soluongsphd"),
                    rs.getDouble("giabansphd")
                );
                list.add(entity);
            }
            rs.getStatement().getConnection().close();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
    
    public List<HoaDonCT> selectByMaHDCT(String key) {
        return this.selectBySql(SELECT_BY_ID, "%" + key + "%", "%" + key + "%" );
    }
    
    public List<HoaDonCT> selectByMaHD(String key) {
        return this.selectBySql(SELECT_BY_MaHD, key );
    }
    
    public List<HoaDonCT> searchByKeyword(String keyword) {
        String sql = "SELECT * FROM HoaDonCT WHERE mahdct LIKE ? or mahd like ?";
        return selectBySql(sql, "%" + keyword + "%", "%" + keyword + "%");
    }
    
    public List<HoaDonCT> searchBySP_HD(String keyword, String Key) {
        String sql = "SELECT * FROM HoaDonCT WHERE mahd LIKE ? and masphdct like ?";
        return selectBySql(sql, "%" + keyword + "%", "%" + Key + "%");
    }
}


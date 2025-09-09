/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Model.HoaDon;
import Ultils.XAuth;
import Ultils.XDate;
import Ultils.XJDBC;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author skaha
 */

public class HoaDonDAO extends Dao.EduSysDao<HoaDon, String> {
    final String INSERT_HD = "{call ThemHoaDon ( ?, ?, ?)}";
    final String UPDATE_HD = "{call SuaHoaDon (?, ?, ?, ?)}";
    final String DELETE_HD = "{call XoaHoaDon (?)}";
    final String SELECT_ALL_HD = "select * from HDTong";
    public static String SELECT_BY_ID_SQL = "SELECT * FROM HDTong WHERE mahd=?";
    public static String SELECT_BY_KEYWORD_SQL = "SELECT * FROM HDTong WHERE mahd LIKE ? ";

    @Override
    public void insert(HoaDon entity) {
        try {
            XJDBC.update(INSERT_HD,
                entity.getMakh(),
                    XDate.now(),
                XAuth.user.getManv()
            );
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(HoaDon entity) {
        try {
            XJDBC.update(UPDATE_HD,
                entity.getMahd(),
                entity.getMakh(),
                entity.getNgayLapHD(),
                entity.getManv()
            );
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String mahd) {
        XJDBC.update(DELETE_HD, mahd);
    }

    @Override
    public List<HoaDon> selectAll() {
        return selectBySql(SELECT_ALL_HD);
    }

    @Override
    public HoaDon selectById(String mahd) {
        List<HoaDon> list = selectBySql(SELECT_BY_ID_SQL, mahd);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    protected List<HoaDon> selectBySql(String sql, Object... args) {
        List<HoaDon> list = new ArrayList<>();
        try {
            ResultSet rs = XJDBC.query(sql, args);
            while (rs.next()) {
                HoaDon entity = new HoaDon(
                    rs.getString("mahd"),
                    rs.getString("makh"),
                    rs.getDate("ngaylaphd"),
                    rs.getString("manv"),
                    rs.getDouble("Tonggia")
                );
                list.add(entity);
            }
            rs.getStatement().getConnection().close();
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return list;
    }
    
    public List<HoaDon> selectByKeyword(String key) {
        return this.selectBySql(SELECT_BY_KEYWORD_SQL, "%" + key + "%");
    }
}


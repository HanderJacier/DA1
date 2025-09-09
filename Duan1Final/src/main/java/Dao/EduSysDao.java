/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import java.util.List;

/**
 * Khởi tạo lớp DAO cha trừu tượng với các phương thức thêm xóa sửa, truy vấn tìm
 * kếm theo mã hoặc câu lệnh sql
 * 
 * @author Vũ Duy
 */
abstract public class EduSysDao<EntityType, KeyType> {
    abstract public void insert(EntityType entity);

    abstract public void update(EntityType entity);

    abstract public void delete(KeyType id);

    abstract public EntityType selectById(KeyType id);

    abstract public List<EntityType> selectAll();

    abstract protected List<EntityType> selectBySql(String sql, Object... args);
}

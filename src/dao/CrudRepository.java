package dao;

import java.sql.SQLException;
import java.util.List;

public interface CrudRepository<T> {
    boolean insert(T entity) throws SQLException;
    boolean update(T entity) throws SQLException;
    boolean delete(int id) throws SQLException;
    List<T> getAll() throws SQLException;
    List<T> search(String keyword) throws SQLException;
}
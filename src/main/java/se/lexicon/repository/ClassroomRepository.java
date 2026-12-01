package se.lexicon.repository;

import se.lexicon.model.Classroom;
import java.sql.SQLException;
import java.util.List;

public interface ClassroomRepository {

    // CREATE
    int save(Classroom classroom) throws SQLException;

    // READ
    Classroom findById(int id) throws SQLException;
    List<Classroom> findAll() throws SQLException;

    // UPDATE
    boolean update(Classroom classroom) throws SQLException;

    // DELETE
    boolean delete(int id) throws SQLException;
}
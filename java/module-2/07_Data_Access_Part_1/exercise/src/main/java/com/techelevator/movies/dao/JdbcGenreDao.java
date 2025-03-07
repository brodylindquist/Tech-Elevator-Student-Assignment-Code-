package com.techelevator.movies.dao;

import com.techelevator.movies.model.Collection;
import com.techelevator.movies.model.Genre;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcGenreDao implements GenreDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcGenreDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Genre> getGenres() {
        List<Genre> result_list = new ArrayList<>();
        String sql = "SELECT * FROM genre;";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql);
        while (sql_result.next()){
            result_list.add(new Genre(sql_result.getInt("genre_id"), sql_result.getString("genre_name")));
        }
        return result_list;
    }

    @Override
    public Genre getGenreById(int id) {
        String sql = "SELECT * FROM genre WHERE genre_id = ? LIMIT 1;";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, id);
        if (sql_result.next()) {
            return new Genre(sql_result.getInt("genre_id"), sql_result.getString("genre_name"));
        }
        return null;
    }

    @Override
    public List<Genre> getGenresByName(String name, boolean useWildCard) {
        List<Genre> result_list = new ArrayList<>();
        String sql = "SELECT * FROM genre WHERE genre_name ILIKE ?";
        if (useWildCard){name = "%" + name + "%";}
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, name);
        while (sql_result.next()){
            result_list.add(new Genre( sql_result.getInt("genre_id"), sql_result.getString("genre_name") ));
        }
        return result_list;
    }
}

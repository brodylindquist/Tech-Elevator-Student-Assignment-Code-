package com.techelevator.movies.dao;

import com.techelevator.movies.model.Movie;
import com.techelevator.movies.model.Person;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

public class JdbcPersonDao implements PersonDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcPersonDao(DataSource dataSource) {

        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Person> getPersons() {
        List<Person> result_list = new ArrayList<>();
        String sql = "SELECT * FROM person;";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql);
        while (sql_result.next()){
            result_list.add(new Person(sql_result.getInt("person_id"), sql_result.getString("person_name"),
                                       sql_result.getDate("birthday") != null ? sql_result.getDate("birthday").toLocalDate() : null,
                                       sql_result.getDate("deathday") != null ? sql_result.getDate("deathday").toLocalDate() : null,
                                       sql_result.getString("biography"), sql_result.getString("profile_path"),
                                       sql_result.getString("home_page")));
        }
        return result_list;
    }

    @Override
    public Person getPersonById(int id) {
        String sql = "SELECT * FROM person WHERE person_id = ?";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, id);
        if (sql_result.next()) {
            return new Person(sql_result.getInt("person_id"), sql_result.getString("person_name"),
                              sql_result.getDate("birthday") != null ? sql_result.getDate("birthday").toLocalDate() : null,
                              sql_result.getDate("deathday") != null ? sql_result.getDate("deathday").toLocalDate() : null,
                              sql_result.getString("biography"), sql_result.getString("profile_path"),
                              sql_result.getString("home_page"));
        }
        return null;
    }

    @Override
    public List<Person> getPersonsByName(String name, boolean useWildCard) {
        List<Person> result_list = new ArrayList<>();
        String sql = "SELECT * FROM person WHERE person_name ILIKE ?";
        if (useWildCard){name = "%" + name + "%";}
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, name);
        while (sql_result.next()){
            result_list.add(new Person(sql_result.getInt("person_id"), sql_result.getString("person_name"),
                                       sql_result.getDate("birthday") != null ? sql_result.getDate("birthday").toLocalDate() : null,
                                       sql_result.getDate("deathday") != null ? sql_result.getDate("deathday").toLocalDate() : null,
                                       sql_result.getString("biography"), sql_result.getString("profile_path"),
                                       sql_result.getString("home_page")));
        }
        return result_list;
    }

    @Override
    public List<Person> getPersonsByCollectionName(String collectionName, boolean useWildCard) {
        List<Person> result_list = new ArrayList<>();
        String sql = "SELECT DISTINCT person_id, person_name, birthday, deathday, biography, profile_path, p.home_page FROM person p " +
                     "JOIN movie_actor ma ON ma.actor_id = p.person_id " +
                     "JOIN movie m ON m.movie_id = ma.movie_id " +
                     "JOIN collection c ON c.collection_id = m.collection_id " +
                     "WHERE c.collection_name ILIKE ? " +
                     "ORDER BY person_name;";
        if (useWildCard){collectionName = "%" + collectionName + "%";}
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, collectionName);
        while (sql_result.next()){
            result_list.add(new Person(sql_result.getInt("person_id"), sql_result.getString("person_name"),
                    sql_result.getDate("birthday") != null ? sql_result.getDate("birthday").toLocalDate() : null,
                    sql_result.getDate("deathday") != null ? sql_result.getDate("deathday").toLocalDate() : null,
                    sql_result.getString("biography"), sql_result.getString("profile_path"),
                    sql_result.getString("home_page")));
        }
        return result_list;
    }
}

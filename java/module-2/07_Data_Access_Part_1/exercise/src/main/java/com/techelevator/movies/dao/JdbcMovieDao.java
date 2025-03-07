package com.techelevator.movies.dao;

import com.techelevator.movies.model.Collection;
import com.techelevator.movies.model.Movie;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class JdbcMovieDao implements MovieDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcMovieDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Movie> getMovies() {
        List<Movie> result_list = new ArrayList<>();
        String sql = "SELECT * FROM movie;";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql);
        while (sql_result.next()){
            result_list.add(new Movie(sql_result.getInt("movie_id"), sql_result.getString("title"),
                                      sql_result.getString("overview"), sql_result.getString("tagline"),
                                      sql_result.getString("poster_path"), sql_result.getString("home_page"),
                                      sql_result.getDate("release_date").toLocalDate(), sql_result.getInt("length_minutes"),
                                      sql_result.getInt("director_id"), sql_result.getInt("collection_id")));
        }
        return result_list;
    }

    @Override
    public Movie getMovieById(int id) {
        String sql = "SELECT * FROM movie WHERE movie_id = ?";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, id);
        if (sql_result.next()) {
            return new Movie(sql_result.getInt("movie_id"), sql_result.getString("title"),
                    sql_result.getString("overview"), sql_result.getString("tagline"),
                    sql_result.getString("poster_path"), sql_result.getString("home_page"),
                    sql_result.getDate("release_date").toLocalDate(), sql_result.getInt("length_minutes"),
                    sql_result.getInt("director_id"), sql_result.getInt("collection_id"));
        }
        return null;
    }

    @Override
    public List<Movie> getMoviesByTitle(String title, boolean useWildCard) {
        List<Movie> result_list = new ArrayList<>();
        String sql = "SELECT * FROM movie WHERE title ILIKE ?";
        if (useWildCard){title = "%" + title + "%";}
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, title);
        while (sql_result.next()){
            result_list.add(new Movie(sql_result.getInt("movie_id"), sql_result.getString("title"),
                                      sql_result.getString("overview"), sql_result.getString("tagline"),
                                      sql_result.getString("poster_path"), sql_result.getString("home_page"),
                                      sql_result.getDate("release_date").toLocalDate(), sql_result.getInt("length_minutes"),
                                      sql_result.getInt("director_id"), sql_result.getInt("collection_id")));
        }
        return result_list;
    }

    @Override
    public List<Movie> getMoviesByDirectorNameAndBetweenYears(String directorName, int startYear, int endYear, boolean useWildCard) {
        List<Movie> result_list = new ArrayList<>();
        String start_year = startYear + "-01-01";
        String end_year = endYear + "-12-31";
        directorName = useWildCard ? "%" + directorName + "%" : directorName;
        String sql = "SELECT * FROM movie " +
                     "JOIN person ON director_id = person_id " +
                     "WHERE person_name ILIKE ? AND release_date BETWEEN ? AND ?;";
        SqlRowSet sql_result = jdbcTemplate.queryForRowSet(sql, directorName, Date.valueOf(start_year), Date.valueOf(end_year));
        while (sql_result.next()){
            result_list.add(new Movie(sql_result.getInt("movie_id"), sql_result.getString("title"),
                                      sql_result.getString("overview"), sql_result.getString("tagline"),
                                      sql_result.getString("poster_path"), sql_result.getString("home_page"),
                                      sql_result.getDate("release_date").toLocalDate(), sql_result.getInt("length_minutes"),
                                      sql_result.getInt("director_id"), sql_result.getInt("collection_id")));
        }
        return result_list;
    }
}

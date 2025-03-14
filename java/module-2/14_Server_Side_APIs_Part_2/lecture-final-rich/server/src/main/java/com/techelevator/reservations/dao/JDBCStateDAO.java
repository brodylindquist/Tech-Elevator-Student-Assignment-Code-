package com.techelevator.reservations.dao;


import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Component
public class JDBCStateDAO implements StateDAO {


    private JdbcTemplate jdbc;


    public JDBCStateDAO(DataSource dataSource){

        jdbc = new JdbcTemplate(dataSource);

    }

    public List<String> getStateCodes(){

        List<String> stateCodes = new ArrayList<>();

        String sql = "SELECT state_abbreviation as state_code FROM state ORDER BY state_abbreviation;";

        SqlRowSet rs = jdbc.queryForRowSet(sql);

        while(rs.next()){

            stateCodes.add( rs.getString("state_code"));

        }

        return stateCodes;

    }




}

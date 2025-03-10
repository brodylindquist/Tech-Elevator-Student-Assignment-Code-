package com.techelevator.dao;

import com.techelevator.model.StateSummary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import javax.sql.DataSource;

public class JdbcExploratoryDao implements ExploratoryDao {

    private final JdbcTemplate jdbc;

    public JdbcExploratoryDao(DataSource dataSource){
        this.jdbc = new JdbcTemplate(dataSource);
    }

    @Override
    public StateSummary getStateSummary(String state) {

        StateSummary stSum = null;

        String sql = "SELECT * FROM state_summary WHERE state_abbreviation = ?";

        SqlRowSet rs = jdbc.queryForRowSet(sql, state);

        if(rs.next()) {
            stSum = mapRowToStateSummary(rs);
        }

        return stSum;
    }

    private StateSummary mapRowToStateSummary(SqlRowSet rs){

        StateSummary stSumm = new StateSummary();

        stSumm.setStateAbbreviation( rs.getString("state_abbreviation"));
        stSumm.setAvgStatePopulation( rs.getInt("avg_st_pop"));
        stSumm.setAvgCityPopulation( rs.getInt("avg_cty_pop"));
        stSumm.setCityCount( rs.getInt("cty_basis_cnt"));
        stSumm.setAvgParkArea( rs.getDouble("avg_park_area"));
        stSumm.setParkCount( rs.getInt("parK_basis_cnt"));

        return stSumm;
    }
}

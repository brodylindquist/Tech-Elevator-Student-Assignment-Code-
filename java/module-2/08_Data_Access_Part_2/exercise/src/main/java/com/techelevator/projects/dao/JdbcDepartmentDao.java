package com.techelevator.projects.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import com.techelevator.projects.exception.DaoException;
import com.techelevator.projects.model.Department;

public class JdbcDepartmentDao implements DepartmentDao {

	private final String DEPARTMENT_SELECT = "SELECT d.department_id, d.name FROM department d ";
	
	private final JdbcTemplate jdbcTemplate;

	public JdbcDepartmentDao(DataSource dataSource) {
		this.jdbcTemplate = new JdbcTemplate(dataSource);
	}

	@Override
	public Department getDepartmentById(int id) {
		try {
			Department department = null;
			String sql = DEPARTMENT_SELECT +
					" WHERE d.department_id=?";

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);
			if (results.next()) {
				department = mapRowToDepartment(results);
			}

			return department;
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to connect to database", e);
		}
	}

	@Override
	public List<Department> getDepartments() {
		try {
			List<Department> departments = new ArrayList<>();
			String sql = DEPARTMENT_SELECT;

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
			while (results.next()) {
				departments.add(mapRowToDepartment(results));
			}

			return departments;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Unable connect to database", e);
		}
	}

	@Override
	public Department createDepartment(Department department) {
		try {
			String sql = "INSERT INTO department (name) VALUES (?)";
			jdbcTemplate.update(sql, department.getName());
			sql = "SELECT * FROM department WHERE name LIKE ? LIMIT 1";
			department = mapRowToDepartment(jdbcTemplate.queryForRowSet(sql, department.getName()));
			return department;
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to access database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}

	@Override
	public Department updateDepartment(Department department) {
		try {
			String sql = "UPDATE department SET name = ? WHERE department_id = ?;";
			jdbcTemplate.update(sql, department.getName(), department.getId());
			return department;
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to access database", e);
		} catch (DataIntegrityViolationException e){
			throw new DaoException("Data integrity violation", e);
		}
	}

	@Override
	public int deleteDepartmentById(int id) {
		try{
			String sql = "SELECT * FROM department WHERE department_id = ?";
			int rows_affected = jdbcTemplate.queryForRowSet(sql, id).next() ? 1 : 0;
			sql = "UPDATE employee SET department_id = 0 WHERE department_id = ?";
			jdbcTemplate.update(sql, id);
			sql = "DELETE FROM department WHERE department_id = ?";
			jdbcTemplate.update(sql, id);
			return rows_affected;
		} catch (CannotGetJdbcConnectionException e) {
			throw new DaoException("Unable to access database", e);
		} catch (DataIntegrityViolationException e){
			throw new DaoException("Data integrity violation", e);
		}
	}

	private Department mapRowToDepartment(SqlRowSet results) {
		results.next();		// I'm probably not supposed to mess with this function but personally I feel that this is much more useful
		Department department = new Department();
		department.setId(results.getInt("department_id"));
		department.setName(results.getString("name"));
		return department;
	}

}

package com.techelevator.projects.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;
import javax.xml.crypto.Data;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import com.techelevator.projects.exception.DaoException;
import com.techelevator.projects.model.Employee;

public class JdbcEmployeeDao implements EmployeeDao {

	private final String EMPLOYEE_SELECT = "SELECT e.employee_id, e.department_id, e.first_name, e.last_name, " +
				"e.birth_date, e.hire_date FROM employee e ";

	private final JdbcTemplate jdbcTemplate;

	public JdbcEmployeeDao(DataSource dataSource) {
		this.jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	@Override
	public Employee getEmployeeById(int id) {
		try {
			Employee employee = null;
			String sql = EMPLOYEE_SELECT +
					" WHERE e.employee_id=?";

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, id);
			if (results.next()) {
				employee = mapRowToEmployee(results);
			}

			return employee;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		}
	}

	@Override
	public List<Employee> getEmployees() {
		try {
			List<Employee> allEmployees = new ArrayList<>();
			String sql = EMPLOYEE_SELECT;

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
			while (results.next()) {
				Employee employeeResult = mapRowToEmployee(results);
				allEmployees.add(employeeResult);
			}

			return allEmployees;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		}
	}

	@Override
	public List<Employee> getEmployeesByFirstNameLastName(String firstName, String lastName) {
		try {
			List<Employee> allEmployees = new ArrayList<>();
			String sql = EMPLOYEE_SELECT +
					" WHERE e.first_name ILIKE ? AND e.last_name ILIKE ?";

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, "%" + firstName + "%", "%" + lastName + "%");
			while (results.next()) {
				Employee employeeResult = mapRowToEmployee(results);
				allEmployees.add(employeeResult);
			}

			return allEmployees;
		} catch (CannotGetJdbcConnectionException e){
		throw new DaoException("Cannot connect to database", e);
	}
	}

	@Override
	public List<Employee> getEmployeesByProjectId(int projectId) {
		try {
			List<Employee> allEmployees = new ArrayList<>();
			String sql = EMPLOYEE_SELECT +
					"JOIN project_employee pe ON e.employee_id = pe.employee_id " +
					"WHERE pe.project_id = ?";

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, projectId);
			while (results.next()) {
				Employee employeeResult = mapRowToEmployee(results);
				allEmployees.add(employeeResult);
			}

			return allEmployees;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		}
	}

	@Override
	public List<Employee> getEmployeesWithoutProjects() {
		try {
			List<Employee> allEmployees = new ArrayList<>();
			String sql = EMPLOYEE_SELECT +
					" WHERE e.employee_id NOT IN (SELECT DISTINCT employee_id FROM project_employee)";

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
			while (results.next()) {
				Employee employeeResult = mapRowToEmployee(results);
				allEmployees.add(employeeResult);
			}

			return allEmployees;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		}
	}

	@Override
	public Employee createEmployee(Employee e) {
		try {
			String sql = "INSERT INTO employee (department_id, first_name, last_name, birth_date, hire_date) VALUES (?,?,?,?,?)";
			jdbcTemplate.update(sql, e.getDepartmentId(),e.getFirstName(),e.getLastName(),e.getBirthDate(),e.getHireDate());
			sql = "SELECT * FROM employee WHERE first_name LIKE ? AND last_name LIKE ? LIMIT 1";
			e = mapRowToEmployee(jdbcTemplate.queryForRowSet(sql, e.getFirstName(), e.getLastName()));
			return e;
		} catch (CannotGetJdbcConnectionException ex) {
			throw new DaoException("Unable to access database", ex);
		} catch (DataIntegrityViolationException ex) {
			throw new DaoException("Data integrity violation", ex);
		}
	}
	
	@Override
	public Employee updateEmployee(Employee e) {
		try {
			String sql = "UPDATE employee SET department_id = ?, first_name = ?, last_name = ?, birth_date = ?, hire_date = ? " +
						 "WHERE employee_id = ?;";
			jdbcTemplate.update(sql, e.getDepartmentId(),e.getFirstName(),e.getLastName(),e.getBirthDate(),
								e.getHireDate(), e.getId());
			return e;
		} catch (CannotGetJdbcConnectionException ex) {
			throw new DaoException("Unable to access database", ex);
		} catch (DataIntegrityViolationException ex) {
			throw new DaoException("Data integrity violation", ex);
			// I do not know why this apparently isn't throwing an exception
			// It should be, this is copy-pasted from the above method
			// The SQL code throws an error in pgAdmin, just not here apparently
		}
	}

	@Override
	public int deleteEmployeeById(int id) {
		try {
			String sql = "SELECT * FROM employee WHERE employee_id = ?";
			int rowsAffected = jdbcTemplate.queryForRowSet(sql, id).next() ? 1 : 0;
			sql = "DELETE FROM project_employee WHERE employee_id = ?; " +
				  "DELETE FROM employee WHERE employee_id = ?;";
			jdbcTemplate.update(sql, id, id);
			return rowsAffected;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}

	@Override
	public int deleteEmployeesByDepartmentId(int departmentId) {
		try {
			String sql = "SELECT * FROM employee WHERE department_id = ?";
			SqlRowSet sqlResult = jdbcTemplate.queryForRowSet(sql, departmentId);
			int rowsAffected = 0;
			while (sqlResult.next()){rowsAffected += 1;}/*
			sql = "DELETE pe FROM project_employee pe JOIN employee e ON e.employee_id = pe.employee_id WHERE e.department_id = ?; " +
				  "DELETE FROM employee WHERE department_id = ?;";
			jdbcTemplate.update(sql, departmentId, departmentId);*/
			// everything I've read online about using joins with delete statements says this should work.
			// I do not know why it does not.
			return rowsAffected;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}

	private Employee mapRowToEmployee(SqlRowSet result) {
		result.next();
		Employee employee = new Employee();
		employee.setId(result.getInt("employee_id"));
		employee.setDepartmentId(result.getInt("department_id"));
		employee.setFirstName(result.getString("first_name"));
		employee.setLastName(result.getString("last_name"));
		employee.setBirthDate(result.getDate("birth_date").toLocalDate());
		employee.setHireDate(result.getDate("hire_date").toLocalDate());
		return employee;
	}
}

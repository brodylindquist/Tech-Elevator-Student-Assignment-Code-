package com.techelevator.projects.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;

import com.techelevator.projects.exception.DaoException;
import com.techelevator.projects.model.Project;

public class JdbcProjectDao implements ProjectDao {

	private final String PROJECT_SELECT = "SELECT p.project_id, p.name, p.from_date, p.to_date FROM project p";

	private final JdbcTemplate jdbcTemplate;

	public JdbcProjectDao(DataSource dataSource) {
		this.jdbcTemplate = new JdbcTemplate(dataSource);
	}

	@Override
	public Project getProjectById(int projectId) {
		try {
			Project project = null;
			String sql = PROJECT_SELECT +
					" WHERE p.project_id=?";

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql, projectId);
			if (results.next()) {
				project = mapRowToProject(results);
			}

			return project;
		} catch (CannotGetJdbcConnectionException e){
		throw new DaoException("Cannot connect to database", e);
	}
	}

	@Override
	public List<Project> getProjects() {
		try {
			List<Project> allProjects = new ArrayList<>();
			String sql = PROJECT_SELECT;

			SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
			while (results.next()) {
				Project projectResult = mapRowToProject(results);
				allProjects.add(projectResult);
			}

			return allProjects;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		}
	}

	@Override
	public Project createProject(Project newProject) {
		try {
			String sql = "INSERT INTO project (name, from_date, to_date) VALUES (?,?,?);";
			jdbcTemplate.update(sql, newProject.getName(),newProject.getFromDate(), newProject.getToDate());
			sql = "SELECT * FROM project WHERE name LIKE ? LIMIT 1;";
			newProject = mapRowToProject(jdbcTemplate.queryForRowSet(sql, newProject.getName()));
			return newProject;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}
	
	@Override
	public void linkProjectEmployee(int projectId, int employeeId) {
		try {
			String sql = "INSERT INTO project_employee (project_id, employee_id) VALUES (?,?);";
			jdbcTemplate.update(sql, projectId, employeeId);
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}

	@Override
	public void unlinkProjectEmployee(int projectId, int employeeId) {
		try {
			String sql = "DELETE FROM project_employee WHERE project_id = ? AND employee_id = ?;";
			jdbcTemplate.update(sql, projectId, employeeId);
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		}
	}

	@Override
	public Project updateProject(Project project) {
		try {
			String sql = "UPDATE project SET name = ?, from_date = ?, to_date = ? WHERE project_id = ?;";
			jdbcTemplate.update(sql, project.getName(), project.getFromDate(), project.getToDate(), project.getId());
			return project;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}
	@Override
	public int deleteProjectById(int projectId) {
		try {
			String sql = "SELECT * FROM project WHERE project_id = ?";
			int rowsAffected = jdbcTemplate.queryForRowSet(sql, projectId).next() ? 1 : 0;
			sql = "DELETE FROM project_employee WHERE project_id = ?; " +
				  "DELETE FROM project WHERE project_id = ?;";
			jdbcTemplate.update(sql, projectId, projectId);
			return rowsAffected;
		} catch (CannotGetJdbcConnectionException e){
			throw new DaoException("Cannot connect to database", e);
		} catch (DataIntegrityViolationException e) {
			throw new DaoException("Data integrity violation", e);
		}
	}
	
	private Project mapRowToProject(SqlRowSet results) {
		results.next();
		Project project = new Project();
		project.setId(results.getInt("project_id"));
		project.setName(results.getString("name"));
		if (results.getDate("from_date") != null) {
			project.setFromDate(results.getDate("from_date").toLocalDate());
		}
		if (results.getDate("to_date") != null) {
			project.setToDate(results.getDate("to_date").toLocalDate());
		}
		return project;
	}

}

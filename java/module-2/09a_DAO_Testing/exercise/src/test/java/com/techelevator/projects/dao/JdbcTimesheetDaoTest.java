package com.techelevator.projects.dao;

import com.techelevator.projects.model.Timesheet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JdbcTimesheetDaoTest extends BaseDaoTest {

    private static final Timesheet TIMESHEET_1 = new Timesheet(1, 1, 1,
            LocalDate.parse("2021-01-01"), 1.0, true, "Timesheet 1");
    private static final Timesheet TIMESHEET_2 = new Timesheet(2, 1, 1,
            LocalDate.parse("2021-01-02"), 1.5, true, "Timesheet 2");
    private static final Timesheet TIMESHEET_3 = new Timesheet(3, 2, 1,
            LocalDate.parse("2021-01-01"), 0.25, true, "Timesheet 3");
    private static final Timesheet TIMESHEET_4 = new Timesheet(4, 2, 2,
            LocalDate.parse("2021-02-01"), 2.0, false, "Timesheet 4");

    private JdbcTimesheetDao dao;


    @BeforeEach
    public void setup() {
        dao = new JdbcTimesheetDao(dataSource);
    }

    @Test
    public void getTimesheetById_with_valid_id_returns_correct_timesheet() {
        assertTimesheetsMatch(dao.getTimesheetById(TIMESHEET_1.getTimesheetId()), TIMESHEET_1);
        assertTimesheetsMatch(dao.getTimesheetById(TIMESHEET_2.getTimesheetId()), TIMESHEET_2);
        assertTimesheetsMatch(dao.getTimesheetById(TIMESHEET_3.getTimesheetId()), TIMESHEET_3);
        assertTimesheetsMatch(dao.getTimesheetById(TIMESHEET_4.getTimesheetId()), TIMESHEET_4);
    }

    @Test
    public void getTimesheetById_with_invalid_id_returns_null_timesheet() {
        assertEquals(dao.getTimesheetById(0), null);
        assertEquals(dao.getTimesheetById(5), null);
    }

    @Test
    public void getTimesheetsByEmployeeId_with_valid_employee_id_returns_list_of_timesheets_for_employee() {
        List<Timesheet> input = dao.getTimesheetsByEmployeeId(1);
        List<Timesheet> expected = new ArrayList<>();
        expected.add(TIMESHEET_1);
        expected.add(TIMESHEET_2);
        for (int i=0; i<input.size() && i<expected.size(); i++) {
            assertTimesheetsMatch(input.get(i), expected.get(i));
        }

        input = dao.getTimesheetsByEmployeeId(2);
        expected = new ArrayList<>();
        expected.add(TIMESHEET_3);
        expected.add(TIMESHEET_4);
        for (int i=0; i<input.size() && i<expected.size(); i++) {
            assertTimesheetsMatch(input.get(i), expected.get(i));
        }
    }

    @Test
    public void getTimesheetsByEmployeeId_with_invalid_employee_id_returns_empty_list_of_timesheets() {
        List<Timesheet> input = dao.getTimesheetsByEmployeeId(3);
        assertEquals(input, new ArrayList<Timesheet>());

        input = dao.getTimesheetsByEmployeeId(0);
        assertEquals(input, new ArrayList<Timesheet>());
    }

    @Test
    public void getTimesheetsByProjectId_with_invalid_project_id_returns_empty_list_of_timesheets() {
        List<Timesheet> input = dao.getTimesheetsByProjectId(3);
        assertEquals(input, new ArrayList<Timesheet>());

        input = dao.getTimesheetsByProjectId(0);
        assertEquals(input, new ArrayList<Timesheet>());
    }

    @Test
    public void createTimesheet_creates_timesheet() {
        Timesheet input = dao.createTimesheet(TIMESHEET_1);
        assertEquals(input.getDateWorked(), TIMESHEET_1.getDateWorked());
        assertEquals(input.getDescription(), TIMESHEET_1.getDescription());
        input = dao.createTimesheet(TIMESHEET_4);
        assertEquals(input.getHoursWorked(), TIMESHEET_4.getHoursWorked());
        assertEquals(input.getProjectId(), TIMESHEET_4.getProjectId());

    }

    @Test
    public void deleteTimesheetById_deletes_timesheet() {
        int test_id = dao.createTimesheet(TIMESHEET_1).getTimesheetId();
        dao.deleteTimesheetById(test_id);
        assertEquals(dao.getTimesheetById(test_id), null);

    }

    @Test
    public void getBillableHours_returns_correct_total() {
        assertEquals(dao.getBillableHours(1,1), 2.5);
        assertEquals(dao.getBillableHours(1,2), 0.0);
        assertEquals(dao.getBillableHours(2,1), 0.25);
        assertEquals(dao.getBillableHours(2,2), 2.0);
    }

    @Test
    public void getTimesheetsByProjectId_with_valid_project_id_returns_list_of_timesheets_for_project() {
        List<Timesheet> input = dao.getTimesheetsByProjectId(1);
        List<Timesheet> expected = new ArrayList<>();
        expected.add(TIMESHEET_1);
        expected.add(TIMESHEET_2);
        expected.add(TIMESHEET_3);
        for (int i=0; i<input.size() && i<expected.size(); i++) {
            assertTimesheetsMatch(input.get(i), expected.get(i));
        }

        input = dao.getTimesheetsByProjectId(2);
        expected = new ArrayList<>();
        expected.add(TIMESHEET_4);
        for (int i=0; i<input.size() && i<expected.size(); i++) {
            assertTimesheetsMatch(input.get(i), expected.get(i));
        }
    }

    @Test
    public void deleteTimesheetById_returns_0_for_no_timesheets_deleted() {
        assertEquals(dao.deleteTimesheetById(100),0);
    }

    @Test
    public void deleteTimesheetById_returns_1_when_timesheet_deleted() {
        dao.createTimesheet(TIMESHEET_1);
        assertEquals(dao.deleteTimesheetById(1),1);
    }


    private void assertTimesheetsMatch(Timesheet expected, Timesheet actual) {
        assertEquals(expected.getTimesheetId(), actual.getTimesheetId());
        assertEquals(expected.getEmployeeId(), actual.getEmployeeId());
        assertEquals(expected.getProjectId(), actual.getProjectId());
        assertEquals(expected.getDateWorked(), actual.getDateWorked());
        assertEquals(expected.getHoursWorked(), actual.getHoursWorked(), 0.001);
        assertEquals(expected.isBillable(), actual.isBillable());
        assertEquals(expected.getDescription(), actual.getDescription());
    }

}

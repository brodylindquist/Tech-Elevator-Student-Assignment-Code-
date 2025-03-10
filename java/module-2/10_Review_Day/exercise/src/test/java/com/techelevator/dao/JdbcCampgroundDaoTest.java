package com.techelevator.dao;

import com.techelevator.model.Campground;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcCampgroundDaoTest extends BaseDaoTest {

    private CampgroundDao dao;

    @BeforeEach
    public void setup() {
        dao = new JdbcCampgroundDao(dataSource);
    }

    @Test
    public void getCampgroundById_Should_Return_Specific_Campground() {
        Campground campground = dao.getCampgroundById(1);

        assertNotNull(campground, "Returned campground should not be null");
        assertEquals(1, campground.getCampgroundId(), "Incorrect campground returned for ID 1");
    }

    @Test
    public void getCampgroundsByParkId_Should_Return_All_Campgrounds_For_Park() {
        fail();
    }

}

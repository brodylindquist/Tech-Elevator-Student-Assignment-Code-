package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class CigarPartyTest {

    @Test
    public void rangeOfValuesForWeekendTests() {

        // Arrange
        CigarParty party = new CigarParty();

        // Assert
        // Good Parties
		assertTrue(party.haveParty(40, true));
		assertTrue(party.haveParty(60, true));
		assertTrue(party.haveParty(80, true));

        // Bad Parties
		assertFalse(party.haveParty(39, true));
    }

    @Test
    public void rangeOfValuesForWeekdayTests() {

        // Arrange
        CigarParty party = new CigarParty();

        // Assert
        // Good Parties
		assertTrue(party.haveParty(40, false));
		assertTrue(party.haveParty(60, false));

        // Bad Parties
		assertFalse(party.haveParty(39, false));
		assertFalse(party.haveParty(61, false));

    }

}

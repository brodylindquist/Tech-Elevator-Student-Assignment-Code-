package com.techelevator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CigarPartyTest {

    @Test
    public void weekday_40_cigars_should_return_true(){

        int cigars = 40;
        boolean weekend = false;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend), "Party should be true");
    }
    @Test
    public void weekday_60_cigars_should_return_true(){

        int cigars = 60;
        boolean weekend = false;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend), "Party should be true");
    }
    @Test
    public void weekday_47_cigars_should_return_true(){

        int cigars = 47;
        boolean weekend = false;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend), "Party should be true");
    }
    @Test
    public void weekday_39_cigars_should_return_false(){

        int cigars = 39;
        boolean weekend = false;
        CigarParty party = new CigarParty();

        assertFalse(party.haveParty(cigars, weekend), "Party should be false");
    }
    @Test
    public void weekday_61_cigars_should_return_false(){

        int cigars = 61;
        boolean weekend = false;
        CigarParty party = new CigarParty();

        assertFalse(party.haveParty(cigars, weekend), "Party should be false");
    }
    @Test
    public void weekend_40_cigars_should_return_true(){

        int cigars = 40;
        boolean weekend = true;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend));
    }
    @Test
    public void weekend_60_cigars_should_return_true(){

        int cigars = 60;
        boolean weekend = true;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend));
    }
    @Test
    public void weekend_47_cigars_should_return_true(){

        int cigars = 47;
        boolean weekend = true;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend));
    }
    @Test
    public void weekend_61_cigars_should_return_true(){

        int cigars = 61;
        boolean weekend = true;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend));
    }
    @Test
    public void weekend_158_cigars_should_return_true(){

        int cigars = 158;
        boolean weekend = true;
        CigarParty party = new CigarParty();

        assertTrue(party.haveParty(cigars, weekend));
    }
    @Test
    public void weekend_39_cigars_should_return_false(){

        int cigars = 39;
        boolean weekend = true;
        CigarParty party = new CigarParty();

        assertFalse(party.haveParty(cigars, weekend));
    }

}

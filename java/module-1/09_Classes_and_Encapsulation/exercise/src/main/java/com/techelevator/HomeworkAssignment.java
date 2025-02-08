package com.techelevator;

public class HomeworkAssignment {

    private int earnedMarks;
    private int possibleMarks;
    private String submitterName;

    public int getEarnedMarks(){
        return earnedMarks;
    }
    public void setEarnedMarks(int initEarnedMarks){
        earnedMarks = initEarnedMarks;
    }
    public int getPossibleMarks(){
        return possibleMarks;
    }
    public String getSubmitterName(){
        return submitterName;
    }

    public HomeworkAssignment(int possibleMarks, String submitterName){
        this.possibleMarks = possibleMarks;
        this.submitterName = submitterName;
    }


    public String getLetterGrade(){
        double gradePercentage = 1.0*earnedMarks/possibleMarks;
        if (gradePercentage >= .9){return "A";}
        else if (gradePercentage >= .8){return "B";}
        else if (gradePercentage >= .7){return "C";}
        else if (gradePercentage >= .6){return "D";}
        else {return "F";}
    }

}

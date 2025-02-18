package com.techelevator.exceptions;

import java.util.jar.JarOutputStream;

public class ExceptionsDemo {

    public final String[] options = {"First", "Second", "Third"};
    public final String optionsPrompt = "There are %s choices.";

    public static void main(String[] args) {

        ExceptionsDemo exd = new ExceptionsDemo();
        exd.run();

    }

    public void run(){


        try {

            System.out.println( promptBanner( String.format(optionsPrompt, options.length) ));
            displayOptions();
            System.out.println( divAbyB(23,0) );

        }catch(ArithmeticException ax){
            System.out.println("Bad Math");
            //appLog.write(ax.stackTrace);

        }catch(ArrayIndexOutOfBoundsException oob){
            System.out.println("You went too far in the array");
        }catch(Exception ex){

            System.out.println("Something happened I didn't plan for. Please contact admin.");
        }finally {
            System.out.println( promptBanner("END OF OPTIONS"));
        }

    }

    private void displayOptions(){

            for (int i = 0; i < options.length; i++) {
                System.out.println(i + 1 + ": " + options[i]);
            }



    }

    private int divAbyB(int a, int b){
        return a/b;
    }

    private String promptBanner(String s){

        String top = "*".repeat(s.length() + 4) + "\n";
        String bottom = top;

        return top + s + "\n" + bottom;

    }

}

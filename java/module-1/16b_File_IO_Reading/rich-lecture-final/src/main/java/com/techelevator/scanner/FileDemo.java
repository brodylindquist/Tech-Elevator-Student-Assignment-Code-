package com.techelevator.scanner;

import java.io.File;
import java.util.Scanner;

public class FileDemo {

    public static void main(String[] args) {
        FileDemo fd = new FileDemo();
        fd.run();
    }

    public void run(){

        System.out.println();

        String fileToProcess = "";

        while(fileToProcess.equals("")) {
            Scanner userInput = new Scanner(System.in);

            System.out.print("Please enter a file to process: ");
            fileToProcess = userInput.nextLine();

            File selectedFile = new File(fileToProcess);

            System.out.println();

            if (selectedFile.exists()) {

                System.out.println( "Is Directory: " + selectedFile.isDirectory());
                System.out.println( "Is File: " + selectedFile.isFile());

                System.out.println( "Path: " + selectedFile.getAbsolutePath() );

                System.out.println("------------------------------");

                if(selectedFile.isFile()){


                    try( Scanner fileScanner = new Scanner(selectedFile)) {


                        while(fileScanner.hasNextLine()){
                            String property = fileScanner.nextLine();

                            int separatorLocation = property.indexOf(":");

                            String propName = property.substring(0,separatorLocation);
                            String propValue = property.substring(separatorLocation + 1);

                            System.out.println("The " + propName + " value is set to: " + propValue);

                            System.out.println("------------------");

                            //throw new Exception("I'm simulating a failure");



                        }

                    }catch(Exception ex){
                        System.out.println(ex.getMessage());
                    }finally {
                        System.out.println("OOPS");
                    }



                }

            } else {
                System.out.println("No Such File Found");
            }
        }


    }


}

package ui;

import java.io.FileNotFoundException;

// Main class for MyLululemonJacketClosetConsoleApp, welcomes the user, and
// initializes a MyLululemonJacketClosetConsoleApp object and starts the console-based user interface
public class Main {

    public static void main(String[] args) {
        try {
            System.out.println();
            System.out.println("My Lululemon Jacket Closet: Console App :)!");
            MyLululemonJacketClosetConsoleApp myLululemonJacketClosetConsoleApp;
            myLululemonJacketClosetConsoleApp = new MyLululemonJacketClosetConsoleApp();
            myLululemonJacketClosetConsoleApp.start();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }

}

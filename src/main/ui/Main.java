package ui;

import java.io.FileNotFoundException;

// Main class for MyLululemonJacketClosetConsoleApp, welcomes the user, and
// initializes a MyLululemonJacketClosetConsoleApp object and starts the console-based user interface
// JSON implementation code structure credit from: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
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

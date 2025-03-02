package ui;

// main class for MyLululemonJacketClosetConsoleApp, welcomes the user, and
// initializes a MyLululemonJacketClosetConsoleApp object and starts the console-based user interface
public class Main {
    MyLululemonJacketClosetConsoleApp myLululemonJacketClosetConsoleApp;
    
    public static void main(String[] args) {
        System.out.println("Welcome to my project!");
        MyLululemonJacketClosetConsoleApp  myLululemonJacketClosetConsoleApp;
        myLululemonJacketClosetConsoleApp = new MyLululemonJacketClosetConsoleApp();
        myLululemonJacketClosetConsoleApp.start();
    }

}

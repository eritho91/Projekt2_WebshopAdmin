package se.iths.erik.projekt2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Launch {
    public static void main(String[] args) {
        Controller controller = new Controller();
        controller.mainLoop();
    }
}


package zade6;
import java.util.InputMismatchException;
import java.util.Scanner;

abstract public class CheckInputs {

    public static boolean checkDoubleRange(double num, double min, double max) {
        return num >= min && num <= max;
    }

    public static boolean checkIntRange(int num, int min, int max) {
        return num >= min && num <= max;
    }

    public static boolean checkDouble(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean checkInt(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean checkBoolean(String str) {
        try {
            Boolean.parseBoolean(str);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    
}

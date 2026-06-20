package utility;

import java.util.Scanner;

public class InputUtil {
    public static int readInt(Scanner sc){
        while(!sc.hasNextInt()){
            System.out.println("Invalid input. Enter a number.");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }
}

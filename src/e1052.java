import java.io.IOException;
import java.util.Scanner;
public class e1052 {

 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        int sDD;
        String Ci = "";
       
        sDD = input.nextInt();
       
        if (sDD == 1) {
            Ci = "January";
        } else if (sDD == 2) {
            Ci = "February";
        } else if (sDD == 3) {
            Ci = "March";
        } else if (sDD == 4) {
            Ci = "April";
        } else if (sDD == 5) {
            Ci = "May";
        } else if (sDD == 6) {
            Ci = "June";
        } else if (sDD == 7) {
            Ci = "July";
        } else if (sDD == 8) {
            Ci = "August";
        } else if (sDD == 9) {
            Ci = "September";
        } else if (sDD == 10) {
            Ci = "October";
        } else if (sDD == 11) {
            Ci = "November";
        } else if (sDD == 12) {
            Ci = "December";
        } else {
            Ci = "Month not registered";
        }
       
        System.out.println(Ci);
       
        
    }
}
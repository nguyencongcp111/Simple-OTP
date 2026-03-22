import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String password = "test";

        String materialOTP = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        int lengthOTP = 6;
        StringBuilder OTP = new StringBuilder(lengthOTP);

        System.out.println("Nhap mat khau cua ban: ");
        Scanner sc =  new Scanner(System.in);
        String inputPassword = sc.nextLine();

        if (!inputPassword.equals(password)) {
            System.out.println("Sai mat khau");
        }
        else {
            for (int i=0; i<lengthOTP; i++) {
                int index = (int) ((materialOTP.length()) * Math.random());
                OTP.append(materialOTP.charAt(index));
            }
            System.out.println("OTP cua ban la: " +  OTP.toString());
        }

    }
}
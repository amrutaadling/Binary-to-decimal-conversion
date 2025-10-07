import java.util.Scanner;

public class BinaryToDecimal {
    public static int binToDec(int binNum) {
        int pow=0, decimal=0, last;
        while (binNum > 0) {
            last = binNum%10;
            decimal = decimal+ last*(Math.powExact(2, pow));
            pow++;
            binNum/=10;
        }
        return decimal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number to convert : ");
        int num = sc.nextInt();
        System.out.println(binToDec(num));
        sc.close();
    } 
}

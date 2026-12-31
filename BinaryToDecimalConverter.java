import java.util.Scanner;

class Main
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter a Binary Number : ");
        
        long binaryNumber = scn.nextLong();

        long decimalNumber = BinaryToDecimal(binaryNumber);

        System.out.println("Binary Number : " + binaryNumber);
        System.out.println("Decimal Number Equivalent : " + decimalNumber);

    }

    public static long BinaryToDecimal(long binaryNum)
    {
        long decimalEquivalent = 0;
        long lastDigit;
        int power = 0;

        while(binaryNum > 0)
        {
            // getting the rightmost digit after every division by 10
            lastDigit = binaryNum % 10;
            // adding the product of lastDigit and  2^power
            decimalEquivalent += lastDigit * Math.pow(2, power);
            power++;
            binaryNum /= 10;
        }

        return decimalEquivalent;
    }
}

Armstrong Number check using arrays

import java.util.Scanner;

public class ArmstrongArray
 {
    public static void main(String[] args)
 {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int num = sc.nextInt();

        int temp = num;

        String s = String.valueOf(num);

        int n = s.length();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) 
{
            arr[i] = s.charAt(i) - '0';  
        }

   
        int sum = 0;

        for (int d : arr)
 {
            sum += Math.pow(d, n);
        }

        if (sum == num)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }
}

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr = new String[n];
        // Write your solution here.
        // Print each answer on its own line: "FizzBuzz", "Fizz", "Buzz", or the number.
        for(int i=1;i<=n;i++){
            if((i%3 == 0) && (i%5 == 0))
                arr[i-1] = "FizzBuzz";
            else if(i%3 == 0)
                arr[i-1] = "Fizz";
            else if(i%5 == 0)
                arr[i-1] = "Buzz";
            else
                arr[i-1] = Integer.toString(i);
        }

        System.out.println(Arrays.toString(arr));
    }
}

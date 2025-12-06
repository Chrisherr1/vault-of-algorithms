public class Fibonacci {
    public static void main(String[] args) throws Exception {
        //Iterative Version
        //##############################################################################################################################################
        int n = 10;// how many numbers to generate
        int[] fib = new int[n]; //creates an array named fib the size of n

        //base cases
        fib[0] = 0; // index 0 of  array = 0
        fib[1] = 1; // index 1 of array = 1

        //Remember that fibonacci sequence works by taking the last 2 index values and adds them together to get the next index value
        //Algo: F(newIndex) = F(NewIndex - 1)+ F(New Index - 2)

        //Ex: F(index = 5) = F(5-1) + F(5-2) = F(4)+F(3)= values 2+3 = 5
    
        //build sequence iteratively
        for (int i = 2; i < n; i++){
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        // print sequence
        for (int i = 0; i < n; i++) {
            System.out.print(fib[i] + " ");
        }
        //Output: 0 1 1 2 3 5 8 13 21 34
        //O(n) Time, O(n) Space
        //##############################################################################################################################################

        //Space-Optimized Iterative(Best for LARGE N)(what if the array is HUGE?)
        int N = 10; // size of array
        int a = 0;  // starting index
        int b = 1; // 2nd index

        for(int i = 0; i < N; i++){
            System.out.println(a + " "); // print current index
            int next = a + b; // set next = the sum of the last 2 numbers
            a = b;  // set a to be the index b is current in
            b = next; // move b to = the new sum

            // After 2 iterations we get 0 1 1 2 ect
            // Basically we are saving space by not having to need to keep the values in an array.

            // Optimized Iterative: O(n) time, O(1) space
            
        }

        /*Summary:
        If you want all Fibonacci numbers up to n, you usually use an array.(Iterative)
        If you only want the single n-th Fibonacci number, you can just iterate with two variables (no array needed).(Space Optimized Iterative)
         */
    }
}

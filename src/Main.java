
//Problem Statement: All Indices in ArrayObjective: Given an array arr of size $N$ and a target value $x$, you are required to find all the indices at which $x$ occurs in the array.
// The solution must be implemented using recursion.
//Input Format:An integer $N$ (size of the array).$N$ integers representing the elements of the array.An integer $x$ (the value to search for
//.Output Format: Return an array containing all the indices where $x$ is present, sorted in ascending order. If the element is not found, return an empty array.
//
//Input: arr = [1, 2, 3, 2, 4, 2], x = 2

//Output: [1, 3, 5]

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[8];
        System.out.println("Enter elements in array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter element to search");
        int x = sc.nextInt();

        int[] iarr = allIndices(arr, x, 0, 0);
        if (iarr.length== 0){
            System.out.println();
            return;
        }
        for (int i = 0; i <iarr.length; i++) {
            System.out.println(iarr[i]);
        }
    }
    public static int[] allIndices(int[] arr, int x, int idx, int fsf){
        // base case
        if (idx == arr.length) {
            return new int[fsf];
        }

        if (arr[idx]==x){
            int[] iarr = allIndices(arr,x,idx+1,fsf+1);
            iarr[fsf] = idx;
            return iarr;
        }else {
            int[] iarr = allIndices(arr,x,idx+1,fsf);
            return iarr;

        }
    }
}
// Solution Approach -----------------------------------------------------
//Recursion Stack Diagram (Example)
//
//      Input:     arr = [1, 4, 2, 4], x = 4
//        allIndices(idx=0, fsf=0)
// └─ allIndices(idx=1, fsf=0)
//     └─ allIndices(idx=2, fsf=1)   ← match at idx=1
//        └─ allIndices(idx=3, fsf=1)
//             └─ allIndices(idx=4, fsf=2) ← match at idx=3
//        └─ return new int[2]
//        ← iarr[1] = 3
//        ← iarr[0] = 1
//        ← return [1, 3]
//
//        Count while going down, build while coming back up.
//
//        solution:
//        Recursive Traversal: Use recursion to traverse the array, passing a counter (fsf) that increments every time the target element is found.
//
//        Base Case: When the end of the array is reached, initialize a new result array with a size equal to the total count (fsf) found.
//
//        Backtracking Fill: As the recursion unwinds, if the current element matches the target, place its index into the result array at position fsf - 1.
//
//        Final Return: Return the result array through each recursive step until it reaches the original caller.
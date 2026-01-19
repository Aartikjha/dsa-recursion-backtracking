//"Write a recursive function in Java to find and return all subsequences of a given string."
//
//Input: A string (e.g., "abc")Output: An ArrayList of strings containing all subsequences (e.g., ["", "c", "b", "bc", "a", "ac", "ab", "abc"])

//Constraint: Use the "Faith and Expectation" recursive method (Expect that the function works for a smaller string,
//and use that result to build the answer for the current string).


package recursion;
import java.util.*;
import java.io.*;
class GetSubsequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        String str = sc.next();
        ArrayList<String> res = gss(str);
        System.out.println(res);
       }
    public static ArrayList<String> gss(String str) {
    	// base case
        if (str.length() == 0) {
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }
        char ch = str.charAt(0);
        String ros = str.substring(1);
        
        ArrayList<String> rres = gss(ros);
        ArrayList<String> myres = new ArrayList<>();
        for (String rstr : rres){
            myres.add("" + rstr);
        }
        for (String rstr : rres){
             myres.add(ch + rstr);
        }
        return myres;
    }
}
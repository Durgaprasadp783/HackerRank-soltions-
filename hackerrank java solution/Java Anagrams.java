import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        // Write your code here.
        scan.close();
          String[] raw = s.split("[^A-Za-z]+");

        // Collect only non-empty tokens
        ArrayList<String> tokens = new ArrayList<String>();
        for (String t : raw) {
            if (t != null && t.length() > 0) {
                tokens.add(t);
            }
        }

        System.out.println(tokens.size());
        for (String token : tokens) {
            System.out.println(token);
        }
    }
}


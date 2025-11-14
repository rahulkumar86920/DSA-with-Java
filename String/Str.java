package String;

import java.util.Scanner;

public class Str {

    // method to print the character of the string
    // print to print the vowels
    public static void printStr(String str) {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'i' || ch == 'u' || ch == 'o' || ch == 'e') {
                System.out.println(str.charAt(i) + " ");
            }
        }
        System.out.println();
    }

    // method to check string is palindrome or nor
    public static boolean StrPalindrome(String str) {
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                // it ruturns false
                return false;
            }
        }
        return true;
    }

    // method to compare the string
    public static void isStrEqual() {
        String str1 = "Rahul";
        String str2 = "Rahul";
        String str3 = new String("Rahul");

        // equals string functions only check the value stored inside string , it does not check the memory location
        //for the check memory location of the element we use comparator operator like  == or != 
        if (str1.equals(str2)) {
            System.out.println("1 Strings are equsls");
        } else {
            System.out.println("Strings are not equals");
        }

        if (str1.equals(str3)) {
            System.out.println("1 Strings are equsls");
        } else {
            System.out.println("Strings are not equals");
        }
    }

    // method for the subs string
    public static void subString(String str, int si, int ei) {
        char subStr = ' ';
        for (int i = si; i < ei; i++) {
            System.out.print(str.charAt(i) + " ");
        }

    }
    // method to findout the largest string (Compare)
    public static void StringLargest() {
        String fruits[] = { "mango", "apple", "banana" };
        String largest = fruits[0];
        for (int i = 1; i < fruits.length; i++) {
            if (largest.compareTo(fruits[i]) < 0) {
                largest = fruits[i];
            }
        }
        System.out.println(largest);
    }

    // method for the stringBuilder
    public static void StrBuilder() {
        StringBuilder sb = new StringBuilder("");
        for (char ch = 'a'; ch <= 'z'; ch++) {
            sb.append(ch + " ");
        }

        System.out.println(sb);
    }
    // method to convert the each  first letter of the word to upperCase
    public static void upperCase(String str) {
        StringBuilder sb = new StringBuilder(" ");
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && i < str.length() - 1) {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb);
    }
    // method to calculate the how many times lowercase vowels occured enter the by
    public static void countLowerCaseVowels(String str) {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'i' || str.charAt(i) == 'u' || str.charAt(i) == 'e'
                    || str.charAt(i) == 'o') {
                count++;
            }
        }

        System.out.println("Number of time lower vowels occured enter by the user is :" + count);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // strings in java are immutable
        System.out.println("Enterthing :)");
        String info = sc.nextLine();

        countLowerCaseVowels(info);
    }
}

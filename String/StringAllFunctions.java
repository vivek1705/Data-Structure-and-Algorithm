import java.util.Scanner;

public class StringAllFunctions {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter another string for comparison: ");
        String str2 = sc.nextLine();

        System.out.println("\nOriginal String: " + str);

        
        // 1. Length of string
        int length = str.length();
        System.out.println("Length: " + length);

        // 2. Reverse string
        String reverse = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }
        System.out.println("Reversed String: " + reverse);

        // 3. Compare two strings
        System.out.println("Equals(): " + str.equals(str2));
        System.out.println("Equals Ignore Case(): " + str.equalsIgnoreCase(str2));

        // 4. Count vowels and consonants
        int vowels = 0, consonants = 0;
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
                   ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        // 5. Count words
        int words = 1;
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == ' ') {
                words++;
            }
        }
        System.out.println("Words Count: " + words);

        // 6. Count digits, letters, special characters
        int digits = 0, letters = 0, special = 0;
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(ch >= '0' && ch <= '9') {
                digits++;
            }
            else if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                letters++;
            }
            else if(ch != ' ') {
                special++;
            }
        }
        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + special);

        // 7. Remove all whitespaces
        String noSpace = "";
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) != ' ') {
                noSpace = noSpace + str.charAt(i);
            }
        }
        System.out.println("Without Whitespaces: " + noSpace);

        // 8. Remove duplicate characters
        String unique = "";
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(unique.indexOf(ch) == -1) {
                unique = unique + ch;
            }
        }
        System.out.println("Without Duplicate Characters: " + unique);

        // 9. Replace word
        System.out.print("Enter word to replace: ");
        String oldWord = sc.next();

        System.out.print("Enter new word: ");
        String newWord = sc.next();

        String replaced = str.replace(oldWord, newWord);
        System.out.println("After Replacement: " + replaced);

        // 10. Uppercase & Lowercase
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        // 11. Substring
        if(str.length() >= 4) {
            System.out.println("Substring (1 to 4): " + str.substring(1,4));
        }

        // 12. Searching functions
        System.out.println("Contains \"lo\": " + str.contains("lo"));
        System.out.println("Index of 'l': " + str.indexOf('l'));
        System.out.println("Last index of 'l': " + str.lastIndexOf('l'));
        System.out.println("Starts with \"He\": " + str.startsWith("He"));
        System.out.println("Ends with \"lo\": " + str.endsWith("lo"));

        // 13. Trim
        System.out.println("Trimmed String: " + str.trim());

        // 14. Split string
        String parts[] = str.split(" ");
        System.out.println("Split Words:");
        for(int i = 0; i < parts.length; i++) {
            System.out.println(parts[i]);
        }

        // 15. Palindrome check
        String temp = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            temp = temp + str.charAt(i);
        }

        if(str.equals(temp)) {
            System.out.println("String is Palindrome");
        } else {
            System.out.println("String is NOT Palindrome");
        }

        sc.close();
    }
}

/*
==================== DRY RUN ====================

Input:
str = "Hello World 123!!"
str2 = "hello"

Length = 17

Reverse:
"!!321 dlroW olleH"

Compare:
equals() → false
equalsIgnoreCase() → true

Vowels:
e, o, o → 3

Consonants:
H,l,l,W,r,l,d → 7

Words:
"Hello" "World" "123!!" → 3

Digits:
1,2,3 → 3

Letters:
H,e,l,l,o,W,o,r,l,d → 10

Special Characters:
!,! → 2

Remove Whitespaces:
"HelloWorld123!!"

Remove Duplicates:
"Helo Wrd123!!"

Replace:
World → Java
Result: "Hello Java 123!!"

Substring:
index 1 to 4 → "ell"

Searching:
contains("lo") → true
indexOf('l') → 2
lastIndexOf('l') → 9

Split:
Hello
World
123!!

Palindrome:
"Hello World 123!!" ≠ reverse → NOT palindrome

================================================
*/

package DSA.LinearSearch;

public class StringToCharArray {
   
    
    public static void main(String[] args) {
        String name = "Mobassar Tanjim";
        char target = 'j';
        
        System.out.println("Using char array search:");
        System.out.println(searchUsingCharArray(name, target));
        
        System.out.println("\nCharacter positions:");
        printCharacterPositions(name);
        
        System.out.println("\nReverse string:");
        System.out.println(reverseString(name));
        
        System.out.println("\nCount occurrences of '" + target + "':");
        System.out.println(countOccurrences(name, target));
    }
    
    // Function 1: Search character using char array
    static boolean searchUsingCharArray(String str, char target) {
        if (str == null || str.length() == 0) {
            return false;
        }
        
        char[] charArray = str.toCharArray();
        
        for (char c : charArray) {
            if (c == target) {
                return true;
            }
        }
        return false;
    }
    
    // Function 2: Print each character with its position
    static void printCharacterPositions(String str) {
        if (str == null || str.length() == 0) {
            System.out.println("String is empty");
            return;
        }
        
        char[] charArray = str.toCharArray();
        
        for (int i = 0; i < charArray.length; i++) {
            System.out.println("Index " + i + ": '" + charArray[i] + "'");
        }
    }
    
    // Function 3: Reverse a string using char array
    static String reverseString(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        
        char[] charArray = str.toCharArray();
        int left = 0;
        int right = charArray.length - 1;
        
        while (left < right) {
            // Swap characters
            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;
            
            left++;
            right--;
        }
        
        return new String(charArray);
    }
    
    // Function 4: Count occurrences of a character
    static int countOccurrences(String str, char target) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        
        char[] charArray = str.toCharArray();
        int count = 0;
        
        for (char c : charArray) {
            if (c == target) {
                count++;
            }
        }
        return count;
    }
    
    // Function 5: Convert to uppercase using char array
    static String toUpperCase(String str) {
        if (str == null) {
            return null;
        }
        
        char[] charArray = str.toCharArray();
        
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] >= 'a' && charArray[i] <= 'z') {
                // Convert lowercase to uppercase
                charArray[i] = (char) (charArray[i] - 'a' + 'A');
            }
        }
        
        return new String(charArray);
    }
}

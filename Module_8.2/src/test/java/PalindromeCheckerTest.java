import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PalindromeCheckerTest {
    PalindromeChecker palindromeChecker = new PalindromeChecker();
    @Test
   public void testIsPalindrome(){
     assertTrue(palindromeChecker.isPalindrome("radar"));
     assertTrue(palindromeChecker.isPalindrome("Radar"));
     assertTrue(palindromeChecker.isPalindrome("A man, a plan, a canal: Panama!"));


    }
    @Test
    public void testNotPalindrome(){
        assertFalse(palindromeChecker.isPalindrome("hello"));
        assertFalse(palindromeChecker.isPalindrome("hello!"));

    }

}

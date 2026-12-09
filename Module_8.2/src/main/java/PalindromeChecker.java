
public class PalindromeChecker {

    public boolean isPalindrome(String string){

        string = string.toLowerCase();
        string = string.replaceAll("[^a-z0-9]", "");
        int  j = string.length() - 1;

        for(int i = 0; i < j; i++,j --){

            if (string.charAt(i) != string.charAt(j)){
              return false;
            }
        }
        return true;
    }



}

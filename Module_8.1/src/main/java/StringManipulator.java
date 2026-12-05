public class StringManipulator {

    public String concatenate(String string1, String string2){
     return string1 + string2;
    }

    public int findLength(String string){
        int length = string.length();
        return length;
    }

    public String convertToUpperCase(String string){
        String newSentence = string.toUpperCase();
        return newSentence;
    }

    public String convertToLowerCase(String string){
        String lowSentence = string.toLowerCase();
        return lowSentence;
    }

    public boolean containsSubstring(String main,String sub){
        return main.contains(sub);
    }


}

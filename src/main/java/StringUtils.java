public class StringUtils {
    public boolean isPalindrome(String input){
        if(input == null){
            return false;
        }
        String lowerCase = input.toLowerCase();
        StringBuilder sb = new StringBuilder();
        sb.append(lowerCase).reverse();
        return sb.toString().equals(lowerCase);
    }


}

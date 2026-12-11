public class CounterVowel {
    public int countVowels(String input){
        if (input == null){
            return 0;
        }
        String vowel = "AaEeIiOoUu";
        int counter = 0;
        for (char c : input.toCharArray()) {
            if (vowel.contains(String.valueOf(c))){
                counter++;
            }
        }
        return counter;
    }
}

import java.util.HashSet;

public class LongestSubstring_LC3 {
    public int lengthOfLongestSubstring(String s) {
        char[] charArray = s.toCharArray();
        String maxString = "";
        for (int i=0; i < s.length();i++){
            if (s.length()-i < maxString.length()){
                return maxString.length();
            }
            boolean stop = false;
            HashSet<Character> tempSet = new HashSet();
            String outString = "";
            int j = i;
            while (!stop && j < s.length()){

                if (!tempSet.add(charArray[j])){
                    stop = true;
                } else {
                    outString = outString.concat(String.valueOf(charArray[j]));
                }
                j++;
            }
            if (outString.length() > maxString.length()){
                maxString = outString;
            }
        }
        return maxString.length();
    }
}

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

public class Parentheses_LC20 {
    public boolean isValid(String s){

        char[] chars = s.toCharArray();
        Map<Character,Character> pairs = Map.of('}','{',']','[',')','(');

        Stack<Character> parenthesesStack = new Stack<Character>();

        int length = s.length();
        for (int i = 0; i < length;i++){
            if (chars[i] == '(' || chars[i] == '{' || chars[i] == '['){
                parenthesesStack.push(chars[i]);
            } else if (chars[i] == ')' || chars[i] == '}' || chars[i] == ']'){
                if (parenthesesStack.empty()) return false;
                if (parenthesesStack.peek() != pairs.get(chars[i])){
                    return false;
                } else {
                    parenthesesStack.pop();
                }
            } else {
                return false;
            }
        }
        if (!parenthesesStack.empty()){
            return false;
        }

        return true;
    }
}

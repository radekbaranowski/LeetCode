import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.printf("Hello and welcome!\n");

        Wealth_LC1672 solution = new Wealth_LC1672();

        // Case 1
        int[][] case1 = {{1, 2, 3}, {3, 2, 1}};
        //System.out.print(solution.maximumWealth(case1));

        int[][] case2 = {{1,5},{7,3},{3,5}};
        //System.out.print(solution.maximumWealth(case2));

        int[][] case3 = {{2,8,7},{7,1,3},{1,9,5}};
        //System.out.print(solution.maximumWealth(case3));


        LongestSubstring_LC3 solution2 = new LongestSubstring_LC3();

        // Case 1
        String case11 = "dashjgdjgajsd";
        //System.out.println(solution2.lengthOfLongestSubstring(case11));

        // Case 2
        String case12 = "abcabcbb";
        //System.out.println(solution2.lengthOfLongestSubstring(case12));

        Parentheses_LC20 solution3 = new Parentheses_LC20();

        String[] LC20_cases = {"([{}])", "()[]{}","(]","([])","([)]"};


            Arrays.stream(LC20_cases).forEach(s -> {
                try {
                    System.out.println(solution3.isValid(s));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

    }
}

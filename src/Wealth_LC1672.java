public class Wealth_LC1672 {
    public int maximumWealth(int[][] accounts) {
        int accLength = accounts.length;
        int bankLength = accounts[0].length;
        int maxWealth = 0;
        int customerWealth = 0;
        for (int i = 0;i< accLength;i++){
            customerWealth = 0;
            for (int j = 0;j< bankLength;j++){
                customerWealth+=accounts[i][j];
            }
            maxWealth = Math.max(customerWealth,maxWealth);
        }
        return maxWealth;
    }
}

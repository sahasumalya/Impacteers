import java.util.ArrayList;
import java.util.List;

class BurstBalloons {
    public int maxCoins(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        arr.add(1);
        for(int i=0;i<nums.length;i++){
            arr.add(nums[i]);
        }
        arr.add(1);
        int[][] dp = new int[arr.size()][arr.size()];
        for(int len=3;len<=arr.size();len++){
            int start = 0;
            int end = len-1;
            while(end<arr.size()){
                //System.out.println("start="+start+" end="+end);
                if(len==3){
                    dp[start][end] = arr.get(start)*arr.get(start+1)*arr.get(end);
                    //System.out.println(dp[start][end]);
                } else {
                    int maxi = 0;
                    for(int j=start+1;j<end;j++){
                        maxi = Math.max(maxi, arr.get(j)*arr.get(start)*arr.get(end) + dp[start][j] + dp[j][end]);
                    }
                    dp[start][end] = maxi;
                }
                start++;
                end++;
            }
        }

        return dp[0][arr.size()-1];
    }
}

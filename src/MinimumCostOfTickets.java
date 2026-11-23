import java.util.TreeMap;

class MinimumCostOfTickets {
    public int mincostTickets(int[] days, int[] costs) { // 3 6 7
        int dp[] = new int[days.length];
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for(int i=0;i<days.length;i++){
            treeMap.put(days[i], i);
        }

        for(int i=0;i<days.length;i++){
            int res = Integer.MAX_VALUE;
            int day = days[i];
            // 1 day pass
            if(treeMap.floorKey(day-1) == null){
                res = Math.min(res, costs[0]);
            } else {
                int prevcost = dp[treeMap.get(treeMap.floorKey(day-1))];
                res = Math.min(res, prevcost + costs[0]);
            }
            // 7 day pass
            if(treeMap.floorKey(day-7) == null){
                res = Math.min(res, costs[1]);
            } else {
                int prevcost = dp[treeMap.get(treeMap.floorKey(day-7))];
                res = Math.min(res, prevcost + costs[1]);
            }
            // 30 day pass
            if(treeMap.floorKey(day-30) == null){
                res = Math.min(res, costs[2]);
            } else {
                int prevcost = dp[treeMap.get(treeMap.floorKey(day-30))];
                res = Math.min(res, prevcost + costs[2]);
            }
            dp[i] = res;
        }
        return dp[days.length-1];
    }
}
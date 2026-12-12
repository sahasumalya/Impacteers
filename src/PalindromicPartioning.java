import java.util.*;

class PalindromicPartioning {
    public List<List<String>> partition(String s) {
        boolean isPalindrome[][] = new boolean[s.length()][s.length()];
        for(int len=1; len<=s.length(); len++){
            int start = 0;
            int end = len-1;
            while(end<s.length()){
                if(len==1 || (len==2 && s.charAt(start)==s.charAt(end))){
                    isPalindrome[start][end] = true;
                } else {
                    isPalindrome[start][end] = (s.charAt(start)==s.charAt(end) && isPalindrome[start+1][end-1]);
                }
                start++;
                end++;
            }
        }

        Map<String, List<List<String>>> hmap = new HashMap<>();
        // key --> i+":"+j;
        List<List<String>> res = divide(isPalindrome, 0, s.length()-1, s, hmap);
        Set<List<String>> res2 = new HashSet<>();
        res2.addAll(res);


        return new ArrayList<>(res2);
    }

    public List<List<String>> divide(boolean isPalindrome[][], int start, int end, String s, Map<String, List<List<String>>> hmap){
        if(hmap.get(start+":"+end)!=null){
            return hmap.get(start+":"+end);
        }
        List<List<String>> res = new ArrayList<>();
        if(start==end){
            List<String> strList = new ArrayList<>();
            strList.add(s.substring(start,start+1));
            res.add(strList);
            hmap.put(start+":"+end, res);
            return res;
        }
        if(isPalindrome[start][end]){
            List<String> strList = new ArrayList<>();
            strList.add(s.substring(start,end+1));
            res.add(strList);
        }
        for(int i=start;i<=end-1;i++){

            List<List<String>> left = divide(isPalindrome, start, i, s, hmap);
            List<List<String>> right = divide(isPalindrome, i+1, end, s, hmap);

            for(int j=0;j<left.size();j++){
                for(int k=0;k<right.size();k++){
                    List<String> newArr = new ArrayList<>(left.get(j));
                    newArr.addAll(right.get(k));
                    res.add(newArr);
                }
            }
        }
        hmap.put(start+":"+end, res);
        return res;
    }
}

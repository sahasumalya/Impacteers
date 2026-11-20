
class RangeSumQuery {
    int[] segmentTree;
    int[] bitArray;
    int [] arr;
    int size;
    public RangeSumQuery(int[] nums) {
        bitArray = new int[nums.length+1];
        arr = new int[nums.length+1];
        segmentTree = new int[nums.length*4];
        size = nums.length;
        for(int i=0;i<nums.length;i++){
            update(i, nums[i]);
            arr[i+1] = nums[i];
        }

        //System.out.println("size="+size);
    }

    public void update(int index, int val) {

        //updatePoint(index, val, 0, 0, size);
        updateByBit(index+1, val);
    }

    public void updateByBit(int index, int val){
        int delta = val - arr[index];
        arr[index] = val;
        while(index<=size){
            bitArray[index] = bitArray[index] + delta;
            index = index + (index & (-index));
        }

    }

    public int queryByBit(int index){
        int sum = 0;
        while(index>0){
            sum = sum + bitArray[index];
            index = index - (index & (-index));
        }
        return sum;

    }

    public int updatePoint(int index, int val, int root, int start, int end){
        //. start, end. ---> start, middle,  middle+1, end
        //System.out.println("start="+start+" end="+end);
        if(start==end){
            int delta = val - segmentTree[root];
            // System.out.println("start="+start+" end="+end+" root="+root+" rootVal="+segmentTree[root]+" deltaroot="+val);
            segmentTree[root] = val;
            return delta;
        }
        int middle = (start+end)/2;
        //System.out.println("middle="+middle);
        int delta = 0;
        if(index > middle){
            delta = updatePoint(index, val, 2*root+2, middle+1, end);
        } else {
            delta = updatePoint(index, val, 2*root+1, start, middle);
        }
        //System.out.println("delta="+delta);
        segmentTree[root] = segmentTree[root] + delta;
        return delta;
    }

    public int sumRange(int left, int right) {
        return queryByBit(right+1) - queryByBit(left);
        //return rangeQuery(left, right, 0, 0, size);
    }

    public int rangeQuery(int left, int right, int root, int start, int end){

        if(left==start && right==end){
            return segmentTree[root];
        }


        int middle = (start+end)/2;
        if(right<=middle){
            return rangeQuery(left, right, 2*root+1, start, middle);
        }
        if(left>middle){
            return rangeQuery(left, right, 2*root+2, middle+1, end);
        }
        //.   start  left  < middle   right   <  end
        int leftSum = rangeQuery(left, Math.min(middle,right), 2*root+1, start, middle);
        int rightSum = rangeQuery(Math.max(middle+1,left), right, 2*root+2, middle+1, end);

        return leftSum + rightSum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */
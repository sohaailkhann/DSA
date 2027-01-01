class Solution {
    public int findPeakElement(int[] nums) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b) -> Integer.compare(b[0],a[0]));
        for(int i=0;i<nums.length;i++){
            pq.offer(new int[]{nums[i],i});
        }
        return pq.peek()[1];
    }
}
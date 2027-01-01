class Solution {
    public int[] maxSubsequence(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(nums[a], nums[b]));

        for(int i=0; i<nums.length; i++){
            pq.add(i);

            if(pq.size() > k){
                pq.poll();
            }
        }

        int[] index = new int[k];

        for(int i=0; i<k; i++){
            index[i] = pq.poll();
        }

        Arrays.sort(index);

        int[] result = new int[k]; 

        for(int i=0; i<k; i++){
            result[i] = nums[index[i]];
        }

        return result;
        
    }
}
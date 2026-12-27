class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;
        while(i < nums1.length && j < nums2.length){
            int num1 = nums1[i];
            int num2 = nums2[j];
            if(num1 == num2){
                result.add(num1);
                i++;
                j++;
            }
            else if(num1 < num2){
                i++;
            }
            else{
                j++;
            }
        }

        int[] ans = new int[result.size()];

        for(int k=0; k < result.size(); k++){
            ans[k] = result.get(k);
        }
        return ans;
    }
}
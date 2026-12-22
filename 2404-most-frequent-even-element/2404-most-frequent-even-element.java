class Solution {
    public int mostFrequentEven(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            if(num % 2 == 0){
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
        }

        int answer = -1;
        int maxFrequency = 0;

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){

            int number = entry.getKey();
            int frequency = entry.getValue();

            if(frequency > maxFrequency || (frequency == maxFrequency && number < answer)){

                maxFrequency = frequency;
                answer = number;
            }
        }
        return answer;
        
    }
}
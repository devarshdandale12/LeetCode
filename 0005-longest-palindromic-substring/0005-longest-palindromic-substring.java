class Solution {
    public String longestPalindrome(String s) {

        String longest = "";

        for(int start = 0; start < s.length(); start++){
            for(int end = start+1; end <= s.length(); end++){
                
                String part = s.substring(start,end);

                if(part.length() > longest.length() && isPalindrome(part)){
                    longest = part;
                }
            }
        }
        return longest;
        
    }

    private boolean isPalindrome(String str){
            int left = 0;
            int right = str.length() - 1;
            while(left < right){
                if(str.charAt(left) != str.charAt(right)){
                    return false;
                }
                left++;
                right--;
            }
            return true;
    }
}
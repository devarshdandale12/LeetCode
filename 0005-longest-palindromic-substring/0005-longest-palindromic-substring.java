class Solution {
    public String longestPalindrome(String s) {

        String longest = "";

        for(int i = 0; i < s.length(); i++){
            String odd = expand(s, i, i);
            String even = expand(s, i, i+1);

            if(expand(s,i,i).length() > longest.length()){
                longest = expand(s,i,i);
            }
            if(even.length() > longest.length()){
                longest = even;
            }
        }
        return longest;

    
    }

    private String expand(String str, int left, int right){
        while(left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)){
            left--;
            right++;
        }
        return str.substring(left + 1, right);
    }
}
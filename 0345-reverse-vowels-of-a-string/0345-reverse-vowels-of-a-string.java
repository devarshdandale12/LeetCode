class Solution {
    public String reverseVowels(String s) {

        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length-1;

        while(left<right){
            
            if(!isVowel(chars[left])){
                left++;
            }
            else if(!isVowel(chars[right])){
                right--;
            }
            else{
                char leftChar = chars[left];
                char rightChar = chars[right];
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
                left++;
                right--;
            }
        }
        return new String(chars);
        
    }

    private boolean isVowel(char ch){
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
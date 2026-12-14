class Solution {
    public boolean isPalindrome(String s) {
        
        if(s.isEmpty()){
            return true;
        }

        int left = 0;
        int right = s.length()-1;

        while (left < right){

            int cAtLeft = s.charAt(left);
            int cAtRight = s.charAt(right);

            if(!Character.isLetterOrDigit(cAtLeft)){
                left++;
            }
            else if(!Character.isLetterOrDigit(cAtRight)){
                right--;
            }
            else{
                if(Character.toLowerCase(cAtLeft) != Character.toLowerCase(cAtRight)){
                    return false;
                }
                left++;
            right--;
            }
            

        }
        return true;
    }
}
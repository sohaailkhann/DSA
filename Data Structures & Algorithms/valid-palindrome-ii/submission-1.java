class Solution {
    public boolean validPalindrome(String s) {
        int l=0,r=s.length()-1;
        while(l<r){
            if(s.charAt(l) !=s.charAt(r)){
                return isPal(s,l+1,r) || isPal(s,l,r-1);
            }
            l++;
            r--;
        }
        return true;
    }
    public boolean isPal(String s,int i,int j){
        while(i<j){
            while((i<j) && !Character.isLetterOrDigit(s.charAt(i))){
                i++;
            }
            while((i<j) && !Character.isLetterOrDigit(s.charAt(j))){
                j--;
            }
            if(s.charAt(i)!=s.charAt(j)) return false;

            i++;
            j--;
        }
        return true;
    }
}

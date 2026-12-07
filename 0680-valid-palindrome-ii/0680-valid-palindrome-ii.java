class Solution {
    public boolean validPalindrome(String s) {
        int l = 0 ; 
        int r = s.length()-1 ; 
        while(l < r){
            if(s.charAt(l) != s.charAt(r)){
                return isPallin(s , l+1 , r) || isPallin(s , l , r-1) ; 
            }

            l++ ; 
            r-- ; 
        }
        return true ; 
    }

    public boolean isPallin(String s , int l , int r){
        while(l < r){
            if(s.charAt(l) != s.charAt(r)){
                 return false ; 
            }

            l++ ; 
            r-- ; 
        }
        return true ;
    }
}
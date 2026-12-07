class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase() ; 
        //System.out.println(s) ; 
        StringBuilder sb = new StringBuilder() ; 
        int l = s.length()-1 ; 
        int i=0 ; 
        while(i <= l){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb.append(s.charAt(i));
            }
            i++ ; 
        }
        String original = sb.toString();
        String result = sb.reverse().toString() ; 

        return original.equals(result) ; 
         
    }
}
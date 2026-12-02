class Solution {
    public boolean isPalindrome(String s) {
        String a="";
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                //a.charAt(i)+=s.charAt(i);    
                a+=Character.toLowerCase(s.charAt(i));            
            }

        }
        for (int i=0;i<a.length();i++){
            if(a.charAt(i)==a.charAt(a.length()-i-1)){
                continue;
            }else{
                return false;
            }
        }
        return true;
    }
}

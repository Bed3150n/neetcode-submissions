class Solution {
    public boolean isPalindrome(String s) {
        String noPunct = s.replaceAll("[^a-zA-Z0-9]","");
        StringBuilder builder = new StringBuilder(noPunct);
        String reversed = builder.reverse().toString();
        if(reversed.toLowerCase().equals(noPunct.toLowerCase())){
            return true;
        }else{
            return false;
        }
        
    }
}

class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arrS = s.toCharArray();
        char[] arrT = t.toCharArray();
        Arrays.sort(arrS);
        Arrays.sort(arrT);
        String sortS = new String(arrS);
        String sortT = new String(arrT);
        if(sortS.equals(sortT)){
            return true;
        }else{
            return false;
        }
        

    }
}

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        } 
        long res1 = 1;
        long res2 = 1;
        int res3 = 0;
        int res4 = 0;
        for(char i: s.toCharArray()){
            int value = i - 'a'+1;
            res1*=value;
            res3+=value;
        }
        for(char i : t.toCharArray()){
            int value = i - 'a'+1;
            res2*=value;
            res4+=value;
        }
        return res1==res2 && res3==res4;
    }
}
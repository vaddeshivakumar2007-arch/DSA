class Solution {
    public String reverseWords(String s) {
        StringBuilder res = new StringBuilder();
        for(String w : s.split(" ")){
            if(res.length()>0){
                res.append(' ');
            }
            res.append(new StringBuilder(w).reverse());
        }
        return res.toString();
    }
}
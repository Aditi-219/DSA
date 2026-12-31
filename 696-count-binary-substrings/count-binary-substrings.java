class Solution {
    public int countBinarySubstrings(String s) {
        int prevGrp=0;
        int currGrp=1;
        int res=0;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)) currGrp++;
            else{
                prevGrp=currGrp;
                currGrp=1;
            }
            if(currGrp<=prevGrp) res++;
        }
        return res;
    }
}
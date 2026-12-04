class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int j=n-1;
        for(int i=0;i<=n-1;i++){
            if(s.charAt(i)==s.charAt(j)) return i;
            j--;
        }
        return -1;
    }
}
class Solution {
    public int kthGrammar(int n, int k) {
        String s = "0";
        for(int i=2; i<=n; i++){
            StringBuilder str = new StringBuilder();
            for(int j=0; j<s.length(); j++){
                if(s.charAt(j)=='0'){
                    str.append("01");
                }
                else{
                    str.append("10");
                }
            }
            s = str.toString();
        }
        return s.charAt(k-1)-'0';
    }
}
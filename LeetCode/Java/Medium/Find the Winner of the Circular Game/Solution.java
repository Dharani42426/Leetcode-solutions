import java.util.*;
class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> li = new ArrayList<>();
        for(int i=1; i<=n; i++){
            li.add(i);
        }
        int i=0;
        while(li.size()>1){
            i = (i+k-1)%li.size();
            li.remove(i);
        }
        return li.get(0);
    }
}
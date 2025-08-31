package Pattern.Splitwise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Splitwise {
    public int minTransfers(int[][] transactions){
        Map<Integer, Integer>adj = new HashMap<>();
        for(int[] txn:transactions){
            int from = txn[0], to = txn[1], amount = txn[2];
            adj.put(from, adj.getOrDefault(from, 0)-amount);
            adj.put(to, adj.getOrDefault(to, 0)+amount);
        }
        List<Integer> balances = new ArrayList<>();
        for(int amount:adj.values()){
            if(amount != 0)balances.add(amount);
        }
        return dfs(balances, 0);
    }
    public int dfs(List<Integer> balances, int currentIndex){
        if(currentIndex >= balances.size())return 0;
        if(balances.get(currentIndex) == 0)return dfs(balances, currentIndex+1);
        int curr = balances.get(currentIndex);
        int maxi = Integer.MAX_VALUE;
        for(int i = currentIndex+1; i < balances.size(); i++){
            int next = balances.get(i);
            if(next + curr < 0){
                balances.set(i, next+curr);
                maxi = Math.min(maxi, 1 + dfs(balances, currentIndex+1));
            }
        }
        return 0;
    }
}

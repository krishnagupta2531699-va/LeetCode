class Solution {
    public int minCost(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele:arr){
            pq.add(ele);
        }
        int cost=0;
        while(pq.size()>1){
            int x=pq.remove();
            int y=pq.remove();
            int sum=x+y;
            cost=cost+sum;
            pq.add(sum);
        }
        return cost;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
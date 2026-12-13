class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        
        for(int ele:stones){
            pq.add(ele);
        }
        while(pq.size()>1){ 
        int x=pq.remove();
        int y=pq.remove();
        if(x-y!=0){
            pq.add(Math.abs(x-y));
        }
        }
        if(pq.size()==0){
            return 0;
        }
        return pq.peek();
    }
}








// class Solution {
//     public int lastStoneWeight(int[] stones) {

//         ArrayList<Integer> arr = new ArrayList<>();

//         for(int ele : stones){
//             arr.add(ele);
//         }

//         while(arr.size() > 1){
//             PriorityQueue<Integer> pq = new PriorityQueue<>();
//             ArrayList<Integer> temp = new ArrayList<>();

//             for(int i = 0; i < arr.size(); i++){
//                 pq.add(arr.get(i));

//                 if(pq.size() > 2){
//                     temp.add(pq.remove());
//                 }
//             }

//             int a = pq.remove();
//             int b = pq.remove();

//             if(b-a != 0){
//                 temp.add(b-a);
//             }

//             arr = temp;
//         }

//         if(arr.size() == 0)
//             return 0;

//         return arr.get(0);
//     }
// }

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
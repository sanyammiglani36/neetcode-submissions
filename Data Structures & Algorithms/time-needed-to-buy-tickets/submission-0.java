class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int n = tickets.length;
        Queue<Integer> queue = new LinkedList<>();
        int time = 0;

        for(int i=0;i<n;i++){
            queue.offer(i);
        }
        while(!queue.isEmpty()){
            int person = queue.poll();
            tickets[person]--;
            time++;

            if(person == k && tickets[person] == 0){
                return time;
            }
            if(tickets[person] > 0){
                queue.offer(person);
            }
        }
        return time;
    }
}
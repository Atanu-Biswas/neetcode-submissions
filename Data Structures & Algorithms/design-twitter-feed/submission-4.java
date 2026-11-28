class Twitter {

    int time;
    Map<Integer,Set<Integer>> follow;
    Map<Integer,List<int[]>> tweetMap;

    public Twitter() {
        time=0;
        follow= new HashMap<>();
        tweetMap= new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{time++,tweetId});
        if(tweetMap.get(userId).size()>10){
            tweetMap.get(userId).remove(0);
        }
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->(Integer.compare(b[0],a[0])));
        Set<Integer> following= new HashSet<>(follow.getOrDefault(userId, new HashSet<>()));
        following.add(userId);
        List<Integer> res= new ArrayList<>();
        for(Integer f: following){
            List<int[]> list= tweetMap.get(f);
            if(Objects.isNull(list) || list.size()<1){
                continue;
            }
            int index= list.size()-1;
            int[] cur= list.get(index);
            pq.add( new int[]{
                cur[0],
                cur[1],
                index,
                f}
                );
        }
        while(!pq.isEmpty() && res.size()<10){
            int[] cur= pq.poll();
            res.add(cur[1]);
            int user=cur[3];
            int index=cur[2]-1;
            if(index>=0){
            pq.add( new int[]{
                tweetMap.get(user).get(index)[0],
                tweetMap.get(user).get(index)[1],
                index,
                user}
                );
            }
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        follow.computeIfAbsent(followerId, k-> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(follow.containsKey(followerId)){
            follow.get(followerId).remove(followeeId);
        }
    }
}

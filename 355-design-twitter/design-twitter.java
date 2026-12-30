class Node{
    int tweetId;
    int uid;
    Node next;
    Node(int tweetId,int uid){
        this.tweetId = tweetId;
        this.uid = uid;
        this.next = null;
    }
}
class Twitter {
    Node head;
    Map<Integer,HashSet<Integer>> followers;
    public Twitter() {
        head = null;
        followers = new HashMap<>();
    }
    public void postTweet(int userId, int tweetId) {
        if(!followers.containsKey(userId)){
            followers.computeIfAbsent(userId,k -> new HashSet<>());
        }
        Node newTweet = new Node(tweetId,userId);
        newTweet.next = head;
        head = newTweet;
    }
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>();
        Node p = head;
        while(p != null && feed.size() < 10){
            int tweetId = p.tweetId;
            if(p.uid == userId || (followers.containsKey(userId) && followers.get(userId).contains(p.uid))){
                feed.add(tweetId);
            }
            p = p.next;
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        followers.computeIfAbsent(followerId,k -> new HashSet<>()).add(followeeId);
    }
    public void unfollow(int followerId, int followeeId) {
        if(!followers.containsKey(followerId))return;
        followers.get(followerId).remove(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */
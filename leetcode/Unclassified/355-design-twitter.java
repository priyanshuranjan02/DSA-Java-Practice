import java.util.*;

class Twitter {

    private static int timestamp = 0;

    private Map<Integer, Tweet> tweets;
    private Map<Integer, Set<Integer>> following;

    class Tweet {
        int id;
        int time;
        Tweet next;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId, timestamp++);

        tweet.next = tweets.get(userId);
        tweets.put(userId, tweet);
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();

        PriorityQueue<Tweet> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.time, a.time)
        );

        if (tweets.containsKey(userId)) {
            pq.offer(tweets.get(userId));
        }

        Set<Integer> users = following.getOrDefault(
            userId, new HashSet<>()
        );

        for (int followee : users) {
            if (tweets.containsKey(followee)) {
                pq.offer(tweets.get(followee));
            }
        }

        while (!pq.isEmpty() && result.size() < 10) {
            Tweet current = pq.poll();

            result.add(current.id);

            if (current.next != null) {
                pq.offer(current.next);
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }

        following.putIfAbsent(followerId, new HashSet<>());
        following.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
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
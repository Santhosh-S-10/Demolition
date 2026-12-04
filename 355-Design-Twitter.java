import java.util.*;

class Twitter {
    private static int timestamp = 0;

    private static class Tweet {
        int id;
        int time;
        Tweet next;

        Tweet(int id) {
            this.id = id;
            this.time = timestamp++;
        }
    }

    private final Map<Integer, Tweet> userTweets;
    private final Map<Integer, Set<Integer>> followMap;

    public Twitter() {
        userTweets = new HashMap<>();
        followMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(tweetId);
        newTweet.next = userTweets.get(userId);
        userTweets.put(userId, newTweet);
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>();
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a, b) -> b.time - a.time);

        // Include the user's own latest tweet
        if (userTweets.containsKey(userId)) {
            maxHeap.offer(userTweets.get(userId));
        }

        // Include the latest tweet from every user they follow
        Set<Integer> followees = followMap.get(userId);
        if (followees != null) {
            for (int followeeId : followees) {
                if (followeeId != userId && userTweets.containsKey(followeeId)) {
                    maxHeap.offer(userTweets.get(followeeId));
                }
            }
        }

        // Extract up to 10 most recent tweets via k-way merge
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            Tweet latest = maxHeap.poll();
            feed.add(latest.id);
            if (latest.next != null) {
                maxHeap.offer(latest.next);
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        followMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        Set<Integer> followees = followMap.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}
class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = deck.length - 1; i >= 0; i--) {
            if (!deque.isEmpty()) {
                deque.offerFirst(deque.pollLast());
            }

            deque.offerFirst(deck[i]);
        }

        int[] ans = new int[deck.length];

        for (int i = 0; i < ans.length; i++) {
            ans[i] = deque.pollFirst();
        }

        return ans;
    }
}
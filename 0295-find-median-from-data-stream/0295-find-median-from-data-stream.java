class MedianFinder {
    PriorityQueue<Integer> small;
    PriorityQueue<Integer> large;

    public MedianFinder() {
        small = new PriorityQueue<>((a, b) -> b - a);
        large = new PriorityQueue<>((a, b) -> a - b);
    }
    
    public void addNum(int num) {
        small.offer(num);

        if (!small.isEmpty() && !large.isEmpty() && small.peek() > large.peek()) {
            large.offer(small.poll());
        }

        if (Math.abs(small.size() - large.size()) > 1) {
            if (small.size() > large.size()) {
                large.offer(small.poll());
            } else {
                small.offer(large.poll());
            }
        }
    }
    
    public double findMedian() {
        if (small.size() == large.size()) {
            return (small.peek() + large.peek()) / (double) 2;
        } else {
            if (small.size() > large.size()) {
                return (double) small.peek();
            } else {
                return (double) large.peek();
            }
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
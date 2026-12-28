class Solution {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {

        int[] dist = {
            getDistance(p1, p2),
            getDistance(p1, p3),
            getDistance(p1, p4),
            getDistance(p2, p3),
            getDistance(p2, p4),
            getDistance(p3, p4)
        };

        Arrays.sort(dist);

        if (dist[0] == 0 || 
            dist[0] != dist[1] ||
            dist[1] != dist[2] ||
            dist[2] != dist[3]) {
            return false;
        }

        if (dist[4] != dist[5]) {
            return false;
        }

        return dist[4] == 2 * dist[0];
    }

    private int getDistance(int[] p1, int[] p2) {
        int dx = p1[0] - p2[0];
        int dy = p1[1] - p2[1];

        return dx * dx + dy * dy;
    }
}
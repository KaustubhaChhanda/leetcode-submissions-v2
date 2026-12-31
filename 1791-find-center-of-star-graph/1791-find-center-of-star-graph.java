class Solution {
    public int findCenter(int[][] edges) {
        int firstU = edges[0][0];
        int firstV = edges[0][1];

        int secondU = edges[1][0];
        int secondV = edges[1][1];

        if (firstU == secondU) {
            return firstU;
        } else if (firstV == secondU) {
            return firstV;
        } else if (firstU == secondV) {
            return firstU;
        } else {
            return firstV;
        }
    }
}
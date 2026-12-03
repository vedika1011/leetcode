class Solution {
    public int findCenter(int[][] edges) {
        //check if first element is present in second edge, if yed the first edge is center else second element of first edge is star
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]) return edges[0][0];
        return edges[0][1];
    }
}
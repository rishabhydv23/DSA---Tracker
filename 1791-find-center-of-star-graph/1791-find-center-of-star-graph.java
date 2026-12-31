class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer>degree = new HashMap<>();

        for(int[] vec:edges){
            int u=vec[0];
            int v=vec[1];

            degree.put(u,degree.getOrDefault(u,0)+1);
            degree.put(v,degree.getOrDefault(v,0)+1);
        }

        for(Map.Entry<Integer, Integer>it : degree.entrySet()){
            if(it.getValue() == edges.length){
                return it.getKey();
            }
        }
        return -1;
    }
}
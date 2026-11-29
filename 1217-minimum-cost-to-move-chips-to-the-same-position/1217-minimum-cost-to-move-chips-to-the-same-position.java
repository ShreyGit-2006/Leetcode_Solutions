class Solution {
    public int minCostToMoveChips(int[] position) {
        int e=0;
        for(int p:position)
        {
            if(p%2==0)
            {
                e++;
            }
        }
        int o=position.length-e;
        return Math.min(e,o);
    }
}
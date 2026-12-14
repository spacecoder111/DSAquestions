class Solution {
    public int hammingDistance(int x, int y) {
        int ans=0;
        for(int i=0;i<31;i++){
            if(((x>>i) & 1) != ((y>>i) & 1)) ans++;
        }
        return ans;
    }
}

// int i=0;
        // while((x>>i)!=0 && (y>>i)!=0) {
        //     if((x>>i)!=(y>>i)) ans++;
        //     i++;
        // }
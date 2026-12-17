class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        long s=0;
        for(int c:chalk) s+=c;
        long y=k%s;
        // if(s<k){
        //     y=k%s;
        // }else{
        //     y=s%k;
        // }

        for(int i=0;i<chalk.length;i++){
            if(y<chalk[i]) return i;
            y-=chalk[i];
            
        }
        return -1;
    }
}
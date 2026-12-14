class Solution {
    public String maxValue(String n, int x) {
        int y=n.length();
        int p=-1;
        StringBuilder sb=new StringBuilder();
        if(n.charAt(0)=='-'){
            int i=1;
            while(i<y){
                int u=n.charAt(i)-'0';
                if(u>x) break;
                i++;
            }
              System.out.println(n.substring(0,i));
            sb.append(n.substring(0,i)).append(x).append(n.substring(i,y));
        }else{
            int i=0;
            while(i<y){
                int u=n.charAt(i)-'0';
                if(u<x) break;
                i++;
            }
            System.out.println(n.substring(0,i));
            sb.append(n.substring(0,i)).append(x).append(n.substring(i,y));
        }
        return sb.toString();
    }
}
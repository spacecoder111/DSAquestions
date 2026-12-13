class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            int x=-1;
            if(i+1<s.length()){
               x=s.charAt(i+1)-48;
               System.out.println(x);
            }
            char ch=s.charAt(i);
            sb.append(ch);
            ch=(char)(ch+x);
            if(x!=-1) sb.append(ch);
        }
        return sb.toString();
    }
}
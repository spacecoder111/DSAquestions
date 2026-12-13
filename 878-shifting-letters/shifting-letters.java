class Solution {
    public String shiftingLetters(String s, int[] shifts) {
         StringBuilder sb=new StringBuilder();
         int j=s.length()-1;
         int x[]=new int[j+1];
         int sum=0;
        for(int i=shifts.length-1;i>=0;i--){
            sum=(sum+shifts[i])%26;
            x[j--]=sum;
        }
        for(int i=0;i<s.length();i++){
            int y=x[i]; 
            System.out.println(x[i]);
            char ch=s.charAt(i);
            ch=(char)('a'+(ch-'a'+y)%26);
            sb.append(ch);
        }
        return sb.toString();
    }
}
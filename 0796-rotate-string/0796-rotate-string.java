class Solution {
    public boolean rotateString(String s, String goal) {
        int n = s.length();
        for(int i=0; i<n; i++){
            String str = s.charAt(n-1) + s.substring(0,n-1);
            if(str.equals(goal)){
                return true;
            }
            else{
                s = str;
            }
        }
        return false;
    }
}
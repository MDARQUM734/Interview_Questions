class Solution {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int freq[] = new int[26];
        for(int i=0; i<letters.length; i++){
            char ch = letters[i];
            freq[ch-'a']++;
        }
        return helper(words,freq,0,score);
    }
    public int helper(String[] words,int freq[],int idx,int score[]){
        if(words.length == idx) return 0;
        int exclude = helper(words,freq,idx+1,score);
        String word = words[idx];
        boolean poss = true;
        int nScore = 0;
        int temp = 0;
        for(int i=0; i<word.length(); i++){
            char ch = word.charAt(i);
            freq[ch-'a']--;
            temp++;
            nScore += score[ch-'a'];
            if(freq[ch-'a'] < 0){
                poss = false;
                break;
            }
        }
        int include = 0;
        if(poss){
            include = nScore + helper(words,freq,idx+1,score);
        }
        for(int i=0; i<temp; i++){
            char ch = word.charAt(i);
            freq[ch-'a']++;
        }
        return Math.max(include,exclude);
    }
}
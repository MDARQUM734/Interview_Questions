class Solution {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int freq[] = new int[26];
        for(char ch : letters){
            freq[ch-'a']++;
        }
        return helper(words,0,freq,score);
    }
    public int helper(String words[],int idx,int freq[],int[] score){
        if(idx == words.length) return 0;
        int exclude = helper(words,idx+1,freq,score);
        String word = words[idx];
        int nScore = 0;
        int processedWord = 0;
        boolean poss = true;
        for(int i=0; i<word.length(); i++){
            char ch = word.charAt(i);
            freq[ch-'a']--;
            processedWord++;
            nScore += score[ch-'a'];
            if(freq[ch-'a'] < 0){
                poss = false;
                break;
            }
        }
        int include = 0;
        if(poss){
            include = nScore + helper(words,idx+1,freq,score);
        }
        for(int i=0; i<processedWord; i++){
            char ch = word.charAt(i);
            freq[ch-'a']++;
        }
        return Math.max(include,exclude);
    }
}
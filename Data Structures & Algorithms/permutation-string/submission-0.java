class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length())return false;

        // fixed window of s1 length 

        int []freq=new int[26];

        for(int i=0;i<s1.length();i++){
           freq[s1.charAt(i)-'a']++;
        }

        int []sfreq=new int [26];

        for(int i=0;i<s1.length();i++){
           sfreq[s2.charAt(i)-'a']++;
        }

        if(matches(freq,sfreq))return true;

        int left=0;

        for(int right=s1.length();right<s2.length();right++){
            sfreq[s2.charAt(left)-'a']--;
            left++;
            sfreq[s2.charAt(right)-'a']++;

            if(matches(freq,sfreq))return true;
        }

        return false;
    }

    public boolean matches(int []freq , int []sfreq){
        for(int i=0;i<26;i++){
            if(freq[i]!=sfreq[i]){
                return false;
            }
        }
        return true;
    }
}

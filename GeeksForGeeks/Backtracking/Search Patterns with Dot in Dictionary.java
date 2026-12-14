class Solution {
    public int countMatches(String[] d, String[] words) {
        // code here
        Trie root=new Trie();
        
        for (String w : d) {
            build(root, 0, w);
        }
        
        int ctr=0;
        for (String w : words) {
            if (find(root, 0, w)) {
                ctr++;
            }
        }
        
        return ctr;
    }
    
    private void build(Trie root, int idx, String w) {
        if (idx==w.length()) {
            root.flag=true;
            return;
        }
        
        int chIdx=w.charAt(idx)-'a';
        
        if (root.chars[chIdx]==null) {
            root.chars[chIdx]=new Trie();
        }
        
        Trie curr=root.chars[chIdx];
        build(curr, idx+1, w);
    }
    
    private boolean find(Trie root, int idx, String w) {
        if (w.length()==idx){
            return root.flag;
        }
        
        int chIdx=w.charAt(idx)>='a'?w.charAt(idx)-'a':-1;
        
        if (chIdx==-1) {
            for (int i=0; i<26; i++) {
                if (root.chars[i]!=null && find(root.chars[i], idx+1, w)) {
                    return true;
                }
            }
        } else {
            Trie curr=root.chars[chIdx];
            
            if (curr!=null && find(curr, idx+1, w)) {
                return true;
            }
        }
        
        return false;
    }
}

class Trie {
    boolean flag;
    Trie[] chars=new Trie[26];
}
class WordDictionary {

    class TrieNode{
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord;
    }

    TrieNode root = new TrieNode();
    public WordDictionary() {

    }

    public void addWord(String word) {
        TrieNode current = root;
        for(int i=0; i<word.length(); i++){
            char letter = word.charAt(i);
            int index = letter-'a';
            if(current.children[index]==null){
                current.children[index]= new TrieNode();
            }
            current=current.children[index];
        }
        current.isEndOfWord=true;
    }

    public boolean search(String word) {
        return searchHelper(root, word, 0);
    }

    private boolean searchHelper(TrieNode current, String word, int pos){
        if(pos==word.length()){
            return current.isEndOfWord;
        }
        char letter = word.charAt(pos);
        if(letter=='.'){
            for(int i=0; i< 26; i++){
                if(current.children[i]==null){
                    continue;
                }
                if(searchHelper(current.children[i], word, pos+1)){
                    return true;
                }
            }
            return false;
        }
        int index = letter-'a';
        if(current.children[index]==null){
            return false;
        }
        return searchHelper(current.children[index], word, pos+1);
    }
}

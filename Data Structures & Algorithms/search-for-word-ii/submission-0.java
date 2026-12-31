class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }
    TrieNode root = new TrieNode();
    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        for(String word : words){
            addWord(word);
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                int index = board[i][j]-'a';
                if(root.children[index]!=null){
                    dfs(board, i, j, root, result);
                }
            }
        }
        return result;
    }

    public void dfs(char[][] board, int i, int j, TrieNode current, List<String> result){
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] == '#') {
            return;
        }
        int index = board[i][j]-'a';
        if(current.children[index]==null){
            return;
        }
        TrieNode next = current.children[index];
        if (next.word != null) {
            result.add(next.word);
            next.word = null; // Avoid duplicate results
        }
        char originalChar = board[i][j];
        board[i][j]='#';

        dfs(board, i-1, j, next, result);
        dfs(board, i+1, j, next, result);
        dfs(board, i, j-1, next, result);
        dfs(board, i, j+1, next, result);

        board[i][j]= originalChar;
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
        current.word=word;
    }
}

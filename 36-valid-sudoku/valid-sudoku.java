class Solution {
    public boolean isValidSudoku(char[][] board) {
       HashSet<Character> set = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            // Check rows
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    if (!set.add(board[i][j])) return false;
                }
            }

            set.clear();

            // Check columns
            for (int k = 0; k < 9; k++) {
                if (board[k][i] != '.') {
                    if (!set.add(board[k][i])) return false;
                }
            }

            set.clear();
        }

        // Check 3x3 boxes
        for (int k = 0; k < 9; k++) {
            int st = (k / 3) * 3;
            int end = (k % 3) * 3;

            for (int i = st; i < st + 3; i++) {
                for (int j = end; j < end + 3; j++) {
                    if (board[i][j] != '.') {
                        if (!set.add(board[i][j])) return false;
                    }
                }
            }

            set.clear();
        }

        return true;
    }

  
        
    
}
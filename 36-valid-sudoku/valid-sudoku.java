class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0 ; i<9 ; i++){
            HashSet<Character> set = new HashSet<>();
            for(int j=0 ; j<9 ; j++){
                char ch = board[i][j];
                if(ch != '.'){
                    if(!set.add(ch)){
                        return false;
                    }
                }
            }
        }
        for(int j=0 ; j<9 ; j++){
            HashSet<Character> set = new HashSet<>();
            for(int i=0 ; i<9 ; i++){
                char ch = board[i][j];
                if(ch != '.'){
                    if(!set.add(ch)){
                        return false;
                    }
                }
            }
        }
        for(int i=0 ; i<9 ; i+=3){
            for(int j=0 ; j<9 ; j+=3){
                HashSet<Character> set = new HashSet<>();
                for(int r=0 ; r<3 ; r++){
                    for(int c=0 ; c<3 ; c++){
                        char ch = board[i+r][j+c];
                        if(ch != '.'){
                            if(!set.add(ch)){
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
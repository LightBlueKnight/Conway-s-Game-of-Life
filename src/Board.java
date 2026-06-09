public class Board {
    private int size;
    private boolean[][] board;

    public Board(){
        this.board = new boolean[10][10];
        this.size = 10;
    }

    public Board(int size){
        if(size > 20) throw new IllegalArgumentException("Nuh uh size too big bro");
        this.board = new boolean[size][size];
        this.size = size;

    }

    public Board(Board original){
        this.board = new boolean[original.size][original.size];
        this.size = original.size;
        for(int i = 0; i < original.size; i++){
            for(int j = 0; j < original.size; j++){
                this.board[i][j] = original.board[i][j];
            }
        }
        

    }

    public void modify(String coord, boolean setValue){
        // System.out.println(coord);
        coord = coord.toLowerCase();
        int row = coord.charAt(0) - 97;
        int col = Integer.parseInt(coord.substring(1));

        this.board[row][col] = setValue;
    }

    public void modify(String[] coords, boolean setValue){
        for(String coord:coords){
            this.modify(coord,setValue);
        }
    }
    
    public boolean tickCell(int row, int col){
        boolean living = this.board[row][col];
        int numLivingNeighbors = countLiving(row, col);
        if(living){
            if(numLivingNeighbors < 2) return false;
            if(numLivingNeighbors <=3) return true;
            return false;
        }
        return numLivingNeighbors == 3;
    }

    public void tick(){
        Board clone = new Board(this);
        for(int i = 0; i < this.size; i++){
            for(int j = 0; j < this.size; j++){
                this.board[i][j] = clone.tickCell(i, j);
            }
        }
    }

    // public int countLiving(int row, int col){
    //     int total = 0;
    //     if(row == this.size - 1 && col == this.size - 1){
    //         total += this.board[row][col-1] ? 1:0;
    //         total += this.board[row-1][col-1] ? 1:0;
    //         total += this.board[row-1][col] ? 1:0;
    //     }
        
    //     if(col == this.size - 1){

    //     }



    // }
    private int countLiving(int row, int col){
        int total = 0;
        if(row == this.size - 1 || col == this.size - 1) return 0;
        if(row == 0 || col == 0) return 0;

        for(int row0 = row - 1; row0 <= row + 1; row0++){
            for(int col0 = col - 1; col0 <= col + 1; col0++){
                total += this.board[row0][col0] ? 1 : 0;
            }
        }

        total -= this.board[row][col]?1:0;
        
        return total;
    }

    @Override
    public String toString(){
        String res = "";
        for(boolean[] row: this.board){
            for(boolean col: row){
                res += ((col?"X":" ") + " ");
            }
            res += "\n";
        }
        return res;
    }
}

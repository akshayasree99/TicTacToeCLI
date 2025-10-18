import java.util.*;

class TicTacGame {

    //i just made this small function to check if the spot is okay to play or not
    public static boolean okayToPlay(int x, int y, char[][] grid) {
        return (x >= 0 && x < 3 && y >= 0 && y < 3 && grid[x][y] == '-');
    }

    //this checks if any player has won or not
    public static boolean someoneWon(char[][] grid, char ch) {
        String line = "" + ch + ch + ch;

        //checking in rows and cols together
        for(int i=0; i<3; i++) {
            String row = "", col = "";
            for(int j=0; j<3; j++) {
                row += grid[i][j];
                col += grid[j][i];
            }
            if(row.equals(line) || col.equals(line))
                return true;
        }

        //diagonals checking part
        String d1 = "" + grid[0][0] + grid[1][1] + grid[2][2];
        String d2 = "" + grid[0][2] + grid[1][1] + grid[2][0];

        if(d1.equals(line) || d2.equals(line)) return true;

        return false;
    }

    //this just displays the current board
    public static void show(char[][] grid) {
        for(char[] row : grid) {
            for(char c : row) {
                System.out.print(" " + c + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("TIC TAC TOE :)");
            System.out.println("rule1 : choose proper index (0-2 both sides)");
            System.out.println("rule2 : try to make 3 same symbols straight or diagonal");
            System.out.print("Player1 name : ");
            String p1 = sc.nextLine();
            System.out.print("Player2 name : ");
            String p2 = sc.nextLine();

            char[][] grid = new char[3][3];
            for(char[] r : grid) Arrays.fill(r, '-');

            boolean turn = true;
            int move = 0;

            //main loop for game
            while(true) {
                show(grid);
                System.out.println();
                String now = turn ? p1 : p2;
                char mark = turn ? 'X' : 'O';
                System.out.print(now + " enter row and column : ");
                int x = sc.nextInt();
                int y = sc.nextInt();

                if(okayToPlay(x, y, grid)) {
                    grid[x][y] = mark;
                    move++;

                    if(someoneWon(grid, mark)) {
                        show(grid);
                        System.out.println(now + " wins the game!!!");
                        break;
                    }

                    if(move == 9) {
                        System.out.println("DRAW !! no one won.");
                        break;
                    }

                    turn = !turn; //switch player
                } else {
                    System.out.println("bro that place is already used or invalid, try again");
                    continue;
                }
            }

            System.out.println("----------------------------------");
            System.out.println("starting new game...");
            sc.nextLine(); //consume newline
        }
    }
}
import java.util.Scanner;

public class MinesweeperGame {
    static char[][] grid;
    static boolean[][] arrRevealed;
    static int[] arrMove = new int[2];
    static boolean bWon, bLost;
    static int iROWS,iCOLUMNS,iMINES,iRemainingCells;
    static Scanner sc = new Scanner(System.in);
    
    private static void initializeGame() { // To initialize grid with empty cells
        for (int i = 0; i < iROWS; i++) {
            for (int j = 0; j < iCOLUMNS; j++) {
                grid[i][j] = '-';
            }
        }
        arrRevealed = new boolean[iROWS][iCOLUMNS];   // To initialize revealed array
        iRemainingCells = iROWS * iCOLUMNS - iMINES; // TO calculate number of remaining cells to be revealed
    }
    
    private static void placeMines() { // To place mines randomly to the grid.
        int minesPlaced = 0;
        while (minesPlaced < iMINES) {
            int row = (int) (Math.random() * iROWS);
            int col = (int) (Math.random() * iCOLUMNS);
            if (grid[row][col] != 'M') {
                grid[row][col] = 'M';
                minesPlaced++;
            }
        }
    }
    private static void calculateAdjacentMines() {  // To calculate the adjacent numbers along the mines for each cell
        for (int i = 0; i < iROWS; i++) {
            for (int j = 0; j < iCOLUMNS; j++) {
                if (grid[i][j] != 'M') {
                    int count = 0;
                    for (int x = -1; x <= 1; x++) {
                        for (int y = -1; y <= 1; y++) {
                            if ((x != 0 || y != 0) && isValidCell(i + x, j + y) && grid[i + x][j + y] == 'M'){
                                count++;
                            }
                        }
                    }
                    if (count > 0) {
                        grid[i][j] = (char) (count + '0');
                    }
                }
            }
        }
    }
    private static boolean isValidCell(int row, int col) { // To check for a valid cell
        return row >= 0 && row < iROWS && col >= 0 && col < iCOLUMNS;
    }
    private static void printGrid() { //To print the grid everytime over the output screen
        System.out.print("                     ");
        for (int j = 0; j < iCOLUMNS; j++) {
            System.out.printf(" %3s    ", j);
        }
        System.out.println(); // To print column numbers on top for reference
        for (int i = 0; i < iROWS; i++) {
            System.out.print("\t          " + i);
            for (int j = 0; j < iCOLUMNS; j++) {
                if (grid[i][j] == 'F') {
                    System.out.printf("\tF");
                } else if (arrRevealed[i][j]) {
                    if (grid[i][j] == '-') {
                        System.out.print("\t");
                    } else {
                        System.out.print("\t" + grid[i][j]);
                    }
                } else {
                    System.out.printf("\t-");
                }
            }
            System.out.println(); // To print the grid
        }
    }
    private static void revealAllCells() { //To reveal all the cells in output screen.
        for (int i = 0; i < iROWS; i++) {
            for (int j = 0; j < iCOLUMNS; j++) {
            	arrRevealed[i][j] = true;
            }
        }
    }
    private static void revealCell(int row, int col) {  //To reveals the cells which have been visited
        if (!isValidCell(row, col) || arrRevealed[row][col]) {
            return;
        }
        arrRevealed[row][col] = true;
        iRemainingCells--;
        if (grid[row][col] == '-') {
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    revealCell(row + x, col + y);
                }
            }
        }
    }
    private static boolean isWin() { //To check if the user has completed the game successfully 
        for (int i = 0; i < iROWS; i++) {
            for (int j = 0; j < iCOLUMNS; j++) {
                if (grid[i][j] != 'M' && !arrRevealed[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    private static void getPlayerMove() { // To take input from the user.
        System.out.print("Enter row number: ");
        arrMove[0] = sc.nextInt();
        System.out.print("Enter column number: ");
        arrMove[1] = sc.nextInt();
    }
    
    private static void gridSize(int gridsize) {
    	
    	// A menu based system for different grid size
    	iROWS = gridsize;
    	iCOLUMNS = gridsize;
    	iMINES = gridsize+1;
        
        grid = new char[iROWS][iCOLUMNS];
    }

    public static void play() {
        initializeGame(); //To initialize grid of game
        printGrid();
        getPlayerMove();
        int row = arrMove[0];
        int col = arrMove[1];
        placeMines(); // To place mines after the first move
        calculateAdjacentMines();
        while (!bWon && !bLost) {
            if (grid[row][col] == 'M') { // To check if player stepped on a mine
                bLost = true;
                revealAllCells();
                printGrid();
                System.out.println("Sorry Game Over! You stepped on a mine.");
                break; 
            } else {
                revealCell(row, col);
                iRemainingCells--;
                printGrid();
                if (isWin()) { // To check if player cleared all non-mine cells
                    bWon = true;
                    System.out.println("Congratulations! You cleared all the mines.");
                    break; 
                }
                getPlayerMove();
                row = arrMove[0];
                col = arrMove[1];
            }
        }
    }

    public static void main(String[] args) {
    	System.out.println("Welcome to Minesweeper!");
    	System.out.println("\nEnter the size of the grid (e.g. 4 for a 4x4 grid):"); 
        int gridsize = sc.nextInt();
        gridSize(gridsize);
        play();
    }
}

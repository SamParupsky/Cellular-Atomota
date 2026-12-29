package gameoflife;

public class LifeModel {

    private static final int SIZE = 40;

    private boolean[][] curGen;
    private boolean[][] nextGen;
    private int genNum;

    public LifeModel() {
        reset();
    }

    public void reset() {
        curGen = new boolean[SIZE][SIZE];
        nextGen = new boolean[SIZE][SIZE];
        genNum = 0;
    }

    /**
     * Determines whether a cell will be alive in the next generation.
     */
    private boolean checkCell(int row, int col) {

        int adjLive = countLivingNeighbors(row, col);

        if(curGen[row][col]) {
            return adjLive == 2 || adjLive == 3;
        }
        else {
            return adjLive == 3;
        }
    }

    /**
     * Counts the living neighbors surrounding a specified cell.
     */
    private int countLivingNeighbors(int row, int col) {

        int livingNeighbors = 0;

        for(int r = row - 1; r <= row + 1; r++) {
            for(int c = col - 1; c <= col + 1; c++) {

                if(r == row && c == col) {
                    continue;
                }

                if(r < 0 || c < 0 || r >= SIZE || c >= SIZE) {
                    continue;
                }

                if(curGen[r][c]) {
                    livingNeighbors++;
                }
            }
        }

        return livingNeighbors;
    }

    /**
     * Calculates and advances the board by one generation.
     */
    public void updateGeneration() {

        for(int row = 0; row < SIZE; row++) {
            for(int col = 0; col < SIZE; col++) {
                nextGen[row][col] = checkCell(row, col);
            }
        }

        boolean[][] temp = curGen;
        curGen = nextGen;
        nextGen = temp;

        genNum++;
    }

    public void setCell(int row, int col, boolean life) {
        curGen[row][col] = life;
    }

    public boolean getLife(int row, int col) {
        return curGen[row][col];
    }

    public int getSize() {
        return SIZE;
    }

    public String getGenNum() {
        return Integer.toString(genNum);
    }
}

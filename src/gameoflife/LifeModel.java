package gameoflife;

public class LifeModel {
	
	private boolean[][] curGen;
	private boolean[][] nextGen;
	private int genNum;
	
	public LifeModel() {
		reset();
	}
	
	public void reset() {
		curGen = new boolean[40][40];
		nextGen = new boolean[40][40];
		genNum = 0;
	}
	
	/**
	 * checks a specified cell if it should be alive or dead
	 * 
	 * @param row row coordinate of cell to check
	 * @param col column coordinate of cell to check
	 */
	public void checkCell(int row, int col) {
		
	}
	
	/**
	 * counts how many living cells surround a specific cell
	 * 
	 * @param row row coordinate of the cell to check
	 * @param col column coordinate of the cell to check
	 * @return the amount of living neighbors the cell has
	 */
	public int countLivingNeighbors(int row, int col) {
		int livingNeighbors = 0;
		for(int r = row - 1; r <= row + 1; r++) {
			for(int c = col - 1; c <= col + 1; c++) {
				if(c == col && r == row) {
					continue;
				} 
				if(r < 0 || c < 0 || r > 40 || c > 40	) {
					continue;
				}
				else if(curGen[r][c]) {
					livingNeighbors++;
				}
			}
		}
		return livingNeighbors;
	}
	
	
}

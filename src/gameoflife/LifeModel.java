package gameoflife;

import java.beans.PropertyChangeSupport;

public class LifeModel {
	
	private boolean[][] curGen;
	private boolean[][] nextGen;
	private int genNum;
	private PropertyChangeSupport pcs;
	
	public LifeModel() {
		reset();
	}
	
	public void reset() {
		curGen = new boolean[40][40];
		nextGen = new boolean[40][40];
		genNum = 0;
		pcs = new PropertyChangeSupport(this);
	}
	
	/**
	 * checks a specified cell if it should be alive or dead
	 * 
	 * @param row row coordinate of cell to check
	 * @param col column coordinate of cell to check
	 */
	private boolean checkCell(int row, int col) {
		int adjLive = countLivingNeighbors(row, col);
		
		if(curGen[row][col]) {
			if(adjLive < 2) {
				return false;
			}
			else if(adjLive > 3) {
				return false;
			}
			else {
				return true;
			}
		}
		else {
			if(adjLive == 3) {
				return true;
			}
			else {
				return false;
			}
		}
	}
	
	/**
	 * counts how many living cells surround a specific cell
	 * 
	 * @param row row coordinate of the cell to check
	 * @param col column coordinate of the cell to check
	 * @return the amount of living neighbors the cell has
	 */
	private int countLivingNeighbors(int row, int col) {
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
	
	public void updateGeneartion() {
		for(int row = 0; row < 40; row++) {
			for(int col = 0; col < 40; col++) {
				nextGen[row][col] = checkCell(row, col);
			}
		}
		curGen = nextGen;
		genNum++;
		pcs.firePropertyChange("update", null, null);
	}
	
	public int getGenNum() {
		return genNum;
	}
	
	public boolean[][] getCurGen(){
		return curGen;
	}
	
}

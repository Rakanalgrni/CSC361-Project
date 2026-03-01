import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class SudokuSolver {
	public int[][] board;
	public HashMap<String, Set<Integer>> domains;
	
	public SudokuSolver(int[][] userBoard) throws SudokuConflictException {
        board = userBoard;
        domains = new HashMap<>();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == 0) {
                	Set<Integer> domain = new HashSet<>();
                	for (int d = 1; d <= 9; d++) {
                        if (isValid(i, j, d)) {
                            domain.add(d);
                        }
                    }
                	String key = i + "" + j;
                    domains.put(key, domain);
                }
            }
        }
    }
	
	private boolean isValid(int row, int col, int value) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == value || board[i][col] == value)
                return false;
        }

        int boxRowStart = (row / 3) * 3;
        int boxColStart = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[boxRowStart + i][boxColStart + j] == value)
                    return false;
            }
        }
        return true;
    }
	
	public void checkInitialConflicts() throws SudokuConflictException {
	    for (int row = 0; row < 9; row++) {
	        for (int col = 0; col < 9; col++) {
	            int value = board[row][col];
	            if (value != 0) {
	                board[row][col] = 0;

	                for (int i = 0; i < 9; i++) {
	                    if (board[row][i] == value) {
	                        throw new SudokuConflictException("Conflict found in the row. Please reassign the values.");
	                    }
	                }

	                for (int i = 0; i < 9; i++) {
	                    if (board[i][col] == value) {
	                        throw new SudokuConflictException("Conflict found in the column. Please reassign the values.");
	                    }
	                }

	                int boxRowStart = (row / 3) * 3;
	                int boxColStart = (col / 3) * 3;
	                for (int i = 0; i < 3; i++) {
	                    for (int j = 0; j < 3; j++) {
	                        int currentRow = boxRowStart + i;
	                        int currentCol = boxColStart + j;
	                        if (board[currentRow][currentCol] == value) {
	                            throw new SudokuConflictException("Conflict found in the 3x3 box. Please reassign the values.");
	                        }
	                    }
	                }

	                board[row][col] = value;
	            }
	        }
	    }
	}
	
	public boolean assigns() {

		if (isSolved())
            return true;

		String var = null;
        int minSize = Integer.MAX_VALUE;

        for (String key : domains.keySet()) {
            int size = domains.get(key).size();
            if (size < minSize) {
                minSize = size;
                var = key;
            }
        }

        if (var == null) 
        	return false;

        int row = Integer.parseInt(var.substring(0, 1));
        int col = Integer.parseInt(var.substring(1));

        for (int val : new HashSet<>(domains.get(var))) {
            if (isValid(row, col, val)) {
                HashMap<String, Set<Integer>> oldDomains = Copy(domains);

                board[row][col] = val;
                domains.remove(var);

                if (forwardCheck(row, col, val)) {
                    if (assigns()) return true;
                }

                board[row][col] = 0;
                domains = oldDomains;
            }
        }
        return false;
    }

   
    public boolean forwardCheck(int row, int col, int value) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == 0 && domains.containsKey((row+ "" +i))) {
                domains.get((row+ "" +i)).remove(value);
                if (domains.get((row+ "" +i)).isEmpty()) return false;
            }

            if (board[i][col] == 0 && domains.containsKey((i+ "" +col))) {
                domains.get((i+ "" +col)).remove(value);
                if (domains.get((i+ "" +col)).isEmpty()) return false;
            }

            int boxRow = (row / 3) * 3 + i / 3;
            int boxCol = (col / 3) * 3 + i % 3;
            if (board[boxRow][boxCol] == 0 && domains.containsKey((boxRow+""+boxCol))) {
                domains.get((boxRow+""+boxCol)).remove(value);
                if (domains.get((boxRow+""+boxCol)).isEmpty()) return false;
            }
        }
        return true;
    }
	
	private boolean isSolved() {
		for (int i = 0; i < 9; i++) {
	        for (int j = 0; j < 9; j++) {
	            if (board[i][j] == 0) 
	                return false;
	        }
	    }
	    return true;
	}


	private HashMap<String, Set<Integer>> Copy(HashMap<String, Set<Integer>> original) {
        HashMap<String, Set<Integer>> copy = new HashMap<>();
        for (Entry<String, Set<Integer>> entry : original.entrySet()) {
            copy.put(entry.getKey(), new HashSet<>(entry.getValue()));
        }
        return copy;
    }

	public int[][] SolvedBoard() {
		return board;
	}

}

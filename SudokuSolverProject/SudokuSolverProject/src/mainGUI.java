import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class mainGUI {
	public static void main(String [] args) {
		int[][] board = new int[9][9];
		JFrame frame = new JFrame("Sudoku Solver");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 650);
        frame.setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(9, 9));
        JTextField[][] cells = new JTextField[9][9];
        
        
        
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                cells[row][col] = new JTextField();
                cells[row][col].setHorizontalAlignment(JTextField.CENTER);
                cells[row][col].setFont(new Font("Arial", Font.BOLD, 24));
                if (row <= 2 && col <= 2)
                    cells[row][col].setBackground(new Color(211, 211, 211));
                else if (row <= 2 && col > 5 && col <= 8)
                    cells[row][col].setBackground(new Color(211, 211, 211));
                else if (row > 2 && row <= 5 && col > 2 && col <= 5)
                    cells[row][col].setBackground(new Color(211, 211, 211));
                else if (row > 5 && row <= 8 && col <= 2)
                    cells[row][col].setBackground(new Color(211, 211, 211));
                else if (row > 5 && row <= 8 && col > 5 && col <= 8)
                    cells[row][col].setBackground(new Color(211, 211, 211)); 
              
                panel.add(cells[row][col]);                
            }
        }
    
        JButton solve = new JButton("Solve");
        solve.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 9; j++) {
                        String text = cells[i][j].getText().trim();
                        if (!text.isEmpty()) {
                        	try {
                        		if(Integer.parseInt(text) < 1 || Integer.parseInt(text) > 9) {
                                    JOptionPane.showMessageDialog(frame,"Please enter only numbers \n           from 1 to 9!", "Error", JOptionPane.ERROR_MESSAGE);
                                    return;
                            	}
                                board[i][j] = Integer.parseInt(text);
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(frame,"Please enter only numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                  
                        } else {
                            board[i][j] = 0;
                        }
                    }
                }
                
                try {
                SudokuSolver s = new SudokuSolver(board);
                s.checkInitialConflicts();
                s.assigns();
                int[][] solvedBoard = s.SolvedBoard();
                
                
                JLabel labelSolve = new JLabel("One of the solutions is:");
                labelSolve.setFont(new Font("Arial", Font.BOLD, 24));
                JFrame frameSolve = new JFrame("Solve");
                frameSolve.setSize(650, 650);
                frameSolve.setLocationRelativeTo(null);
                JPanel panelSolve = new JPanel(new GridLayout(9, 9));
                JTextField[][] cellsSolve = new JTextField[9][9];
                for (int row = 0; row < 9; row++) {
                    for (int col = 0; col < 9; col++) {
                    	cellsSolve[row][col] = new JTextField(solvedBoard[row][col]+"");
                    	cellsSolve[row][col].setHorizontalAlignment(JTextField.CENTER);
                    	cellsSolve[row][col].setFont(new Font("Arial", Font.BOLD, 24));
                        if (row <= 2 && col <= 2)
                        	cellsSolve[row][col].setBackground(new Color(211, 211, 211));
                        else if (row <= 2 && col > 5 && col <= 8)
                        	cellsSolve[row][col].setBackground(new Color(211, 211, 211));
                        else if (row > 2 && row <= 5 && col > 2 && col <= 5)
                        	cellsSolve[row][col].setBackground(new Color(211, 211, 211));
                        else if (row > 5 && row <= 8 && col <= 2)
                        	cellsSolve[row][col].setBackground(new Color(211, 211, 211));
                        else if (row > 5 && row <= 8 && col > 5 && col <= 8)
                        	cellsSolve[row][col].setBackground(new Color(211, 211, 211)); 
                      
                        panelSolve.add(cellsSolve[row][col]);                
                    }
                }
                frameSolve.add(labelSolve, BorderLayout.NORTH);
                frameSolve.add(panelSolve, BorderLayout.CENTER);
                frameSolve.setVisible(true);
                }catch(SudokuConflictException e1) {
                    JOptionPane.showMessageDialog(frame,e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        });
        
        
        
        
        frame.add(panel, BorderLayout.CENTER);
        frame.add(solve, BorderLayout.SOUTH);
		frame.setVisible(true);
	}

}

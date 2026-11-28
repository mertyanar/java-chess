package edu.beykent.chessproject.ui;

	import javax.swing.*;
	
public class Screen {
	public static void main(String args[]) {
	SwingUtilities.invokeLater(() -> {
		JFrame screen = new JFrame("Chess");
		screen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Draw Class
		Draw draw = new Draw();
		screen.add(draw);
		screen.pack();
		
		screen.setResizable(false);
		screen.setVisible(true);
		screen.setLocationRelativeTo(null);
		
		// Call method
		draw.launchgame();
	});
}
}

import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        int boardWidth = 600;
        int boardHeight = boardWidth;

        JFrame frame = new JFrame("Snake");
        frame.setSize(boardWidth, boardHeight); // Set size
        frame.setLocationRelativeTo(null);      // Center the window
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);          
        
        SnakeGame snakeGame= new SnakeGame(boardWidth, boardHeight);
            frame.add(snakeGame);   // Make it visible
            frame.pack();
            snakeGame.requestFocus();
    }
}

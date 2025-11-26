package snakeGame;
import  javax.swing.*;

public class snakeGame extends JFrame {
    snakeGame() {
        super("snake game");
        setSize(300 , 300);
        setLocationRelativeTo(null);
        setVisible(true);


    }
    public static void main(String[] args) {
        new snakeGame();
    }
}

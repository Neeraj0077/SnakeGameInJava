package Files;
import javax.swing.JFrame;
import javax.swing.*;

public class GameWindow extends JFrame {
    GameWindow(){
        this.add(new GamePanel());
        this.setTitle("Snake");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        this.setResizable(false);
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null); // set our frame to middle of our computer screen
    }

    public static void main(String[] args) {
        new GameWindow();
    }
}

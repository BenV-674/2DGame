//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Main;

import javax.swing.*;

public class Main
{
    public static void main(String[] args)
    {
        
        JFrame f = new JFrame();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setResizable(false);
        f.setTitle("2D Game");

        GameRunner gameRunner = new GameRunner();
        f.add(gameRunner);

        f.pack();
        
        f.setLocationRelativeTo(null);
        f.setVisible(true);

        gameRunner.gameSetup();
        gameRunner.startGame();
    }
}
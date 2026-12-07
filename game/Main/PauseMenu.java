package Main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

import Object.ObjectInteraction;

public class PauseMenu 
{
    Graphics2D g2d;
    GameRunner gr;
    Font arial30;

    public PauseMenu(GameRunner gr)
    {
        this.gr = gr;

        arial30 = new Font("Arial", Font.PLAIN, 30);
    }
    
    public void drawPauseMenu(Graphics2D g2d, ObjectInteraction oi)
    {
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(0, 0 , gr.worldWidth * gr.size, gr.worldHeight * gr.size);
        
        String pauseMessage = "Paused";
        g2d.setFont(arial30);

        g2d.setColor(Color.BLACK);
        g2d.drawString(pauseMessage, 22, 42);

        g2d.setColor(Color.white);
        g2d.drawString(pauseMessage, 20, 40);

        //draw progress w/ progress bar (black bar behind thats always full length
        //then white bar on top that changes length depending on progress)

        drawProgressBar(g2d, oi);
    }

    public void drawProgressBar(Graphics2D g2d, ObjectInteraction oi)
    {
        String message = "Progress";
        g2d.setFont(arial30);

        g2d.setColor(Color.BLACK);
        g2d.drawString(message, gr.width/2 - 58, gr.height - 58);

        g2d.setColor(Color.white);
        g2d.drawString(message, gr.width/2 - 60, gr.height - 60);
        
        Progress p = new Progress(gr);
        double progress = p.getProgress(oi);

        g2d.setColor(Color.BLACK);
        g2d.fillRect(18, gr.height - 52, (gr.width - 36), 14);

        g2d.setColor(Color.WHITE);
        g2d.fillRect(20, gr.height - 50, (int) ((gr.width - 40) * (progress/100 * 1.0)), 10);
    }
}

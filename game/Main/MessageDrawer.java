package Main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class MessageDrawer 
{
    Font arial30;
    Graphics2D g2d;
    
    public MessageDrawer()
    {
        arial30 = new Font("Arial", Font.PLAIN, 30);
    }

    public void drawMessage(Graphics2D g2d, String message, int x, int y)
    {
        g2d.setFont(arial30);
        g2d.setColor(Color.BLACK);
        g2d.drawString(message, x + 2, y + 2);

        g2d.setColor(Color.WHITE);
        g2d.drawString(message, x, y);
    }

    public void drawCoordinates(Graphics2D g2d, String message, int x, int y, GameRunner gr)
    {
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(x - 10, 0, gr.worldWidth - x, y + 10);
        
        g2d.setFont(arial30);
        g2d.setColor(Color.BLACK);
        g2d.drawString(message, x + 2, y + 2);

        g2d.setColor(Color.WHITE);
        g2d.drawString(message, x, y);
    }
}

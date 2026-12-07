//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Object;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import Main.GameRunner;

public class GameObject 
{
    public BufferedImage image;
    public BufferedImage imageAlt;
    public String name;
    public boolean collision = false;
    public int x;
    public int y;
    public Rectangle hitbox = new Rectangle(0, 0, 48, 48);
    public int hitboxDefaultX = 0;
    public int hitboxDefaultY = 0;
    public boolean unlocked = false;
    public String category;

    public void draw(Graphics2D g2d, GameRunner gr)
    {
        int screenX = x - gr.player.x + gr.player.cameraX;
        int screenY = y - gr.player.y + gr.player.cameraY;

        g2d.drawImage(image, screenX, screenY, gr.size, gr.size, null);
    }
}

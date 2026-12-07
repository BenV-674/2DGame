//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package creature;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity 
{
    public int x;
    public int y;
    public int speed;

    public BufferedImage down1, down2, up1, up2, right1, right2, left1, left2;
    public String direction;

    public int frameCounter;
    public int spriteChooser = 1;

    public Rectangle hitbox;
    public int hitboxDefaultX, hitboxDefaultY;
    public boolean collision = false;
}
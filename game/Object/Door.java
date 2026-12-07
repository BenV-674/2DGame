//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Object;

import java.io.File;

import javax.imageio.ImageIO;

public class Door extends GameObject
{
    
    
    public Door()
    {
        name = "door";
        category = "door";
        try 
        {
            image = ImageIO.read(new File("game/Sprites/Objects/Door.png"));
            imageAlt = ImageIO.read(new File("game/Sprites/Objects/Door_opened.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        collision = true;
    }
}

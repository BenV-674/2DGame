//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Object;

import java.io.File;

import javax.imageio.ImageIO;

public class Key extends GameObject 
{
    public Key()
    {
        name = "key";
        category = "key";
        try 
        {
            image = ImageIO.read(new File("game/Sprites/Objects/Key.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package Object;

import java.io.File;

import javax.imageio.ImageIO;

public class Stairs extends GameObject
{
    public Stairs()
    {
        name = "stairs";
        category = "stairs";
        try 
        {
            image = ImageIO.read(new File("game/Sprites/Objects/stairs.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        collision = true;
    }
}

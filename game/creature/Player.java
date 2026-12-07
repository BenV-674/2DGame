//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package creature;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import Main.GameRunner;
import Main.InputHandler;
import Object.ObjectInteraction;

public class Player extends Entity
{
    GameRunner gr;
    InputHandler ih;
    ObjectInteraction oi;
    String map;

    public final int cameraX;
    public final int cameraY;

    public Player(GameRunner gr, InputHandler ih, ObjectInteraction oi)
    {
        this.gr = gr;
        this.ih = ih;
        this.oi = oi;

        defaultValues();
        playerImage();

        hitbox = new Rectangle(8, 16, 28, 28);
        hitboxDefaultX = 8;
        hitboxDefaultY = 16;

        cameraX = gr.width/2 - gr.size/2;
        cameraY = gr.height/2 - gr.size/2;
    }

    public void playerImage()
    {
        try 
        {
            down1 = ImageIO.read(new File("game/Sprites/player/down1.png"));
            down2 = ImageIO.read(new File("game/Sprites/player/down2.png"));

            up1 = ImageIO.read(new File("game/Sprites/player/up1.png"));
            up2 = ImageIO.read(new File("game/Sprites/player/up2.png"));

            right1 = ImageIO.read(new File("game/Sprites/player/right1.png"));
            right2 = ImageIO.read(new File("game/Sprites/player/right2.png"));

            left1 = ImageIO.read(new File("game/Sprites/player/left1.png"));
            left2 = ImageIO.read(new File("game/Sprites/player/left2.png"));
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }

    public void defaultValues()
    {
        x = gr.size * 20;
        y = gr.size * 24;
        speed = 6;
        direction = "down";
        map = "game/Sprites/maps/mainMap.txt";
    }

    public void update()
    {
        if(ih.isPressed && !ih.paused)
        {
            if(ih.pressedUp)
            {
                direction = "up";
            }
            else if(ih.pressedDown)
            {
                direction = "down";
            }
            else if(ih.pressedLeft)
            {
                direction = "left";
            }
            else if(ih.pressedRight)
            {
                direction = "right";
            }

            collision = false;
            gr.cc.checkCollisionTile(this);
            int objIndex = gr.cc.checkCollisionObject(this, true);
            objInteraction(objIndex);

            if(!collision && !ih.paused )
            {
                if(direction.equals("up"))
                {
                    y -= speed;
                }
                else if(direction.equals("down"))
                {
                    y += speed;
                }
                else if(direction.equals("left"))
                {
                    x -= speed;
                }
                else if(direction.equals("right"))
                {
                    x += speed;
                }
            }

            frameCounter++;
            if(frameCounter > 10)
            {
                if(spriteChooser == 1)
                {
                    spriteChooser = 2;
                }
                else if(spriteChooser == 2)
                {
                    spriteChooser = 1;
                }
                frameCounter = 0;
            }
        }
    }

    public void objInteraction(int index)
    {
        if(index != 999)
        {
            String name = gr.obj[gr.currentMap][index].name;
            String classification = gr.obj[gr.currentMap][index].category;

            if(name.equals("key"))
            {
                oi.keyInteraction(classification, index);
            }
            else if(name.equals("door"))
            {
                oi.doorInteraction(classification, index);
            }
            else if(name.equals("stairs"))
            {
                oi.stairInteraction(classification, index, this);
            }
        }
    }

    public void draw(Graphics2D g2d)
    {
        BufferedImage image = down1;

        if(direction.equals("up"))
        {
            if(spriteChooser == 1)
                image = up1;
            else if(spriteChooser == 2)
                image = up2;
        }
        else if(direction.equals("down"))
        {
            if(spriteChooser == 1)
                image = down1;
            else if(spriteChooser == 2)
                image = down2;
        }
        else if(direction.equals("left"))
        {
            if(spriteChooser == 1)
                image = left1;
            else if(spriteChooser == 2)
                image = left2;
        }
        else if(direction.equals("right"))
        {
            if(spriteChooser == 1)
                image = right1;
            else if(spriteChooser == 2)
                image = right2;
        }
        
        g2d.drawImage(image, cameraX, cameraY, gr.size, gr.size, null);
    }
}
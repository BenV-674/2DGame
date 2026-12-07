//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Main;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import Object.Door;
import Object.Key;
import Object.Stairs;

public class ObjectCreator
{
    GameRunner gr;

    public ObjectCreator(GameRunner gr)
    {
        this.gr = gr;
    }

    public void createObject()
    {

        gr.obj[0][1] = new Key();
        gr.obj[0][1].category = "red";
        gr.obj[0][1].x = 20 * gr.size;
        gr.obj[0][1].y = 37 * gr.size;
        try {
            gr.obj[0][1].image = ImageIO.read(new File("game/Sprites/Objects/red_key.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        gr.obj[0][2] = new Door();
        gr.obj[0][2].category = "red";
        gr.obj[0][2].x = 8 * gr.size;
        gr.obj[0][2].y = 9 * gr.size;

        gr.obj[0][0] = new Door();
        gr.obj[0][0].category = "yellow";
        gr.obj[0][0].x = 27 * gr.size;
        gr.obj[0][0].y = 24 * gr.size;

        gr.obj[1][0] = new Door();
        BufferedImage temp = gr.obj[1][0].image;
        gr.obj[1][0].image = gr.obj[1][0].imageAlt;
        gr.obj[1][0].imageAlt = temp;
        gr.obj[1][0].collision = false;
        gr.obj[1][0].x = 8 * gr.size;
        gr.obj[1][0].y = 11 * gr.size;

        gr.obj[1][1] = new Stairs();
        gr.obj[1][1].category = "red";
        gr.obj[1][1].x = 13 * gr.size;
        gr.obj[1][1].y = 7 * gr.size;

        gr.obj[2][0] = new Stairs();
        gr.obj[2][0].category = "red";
        gr.obj[2][0].x = 13 * gr.size;
        gr.obj[2][0].y = 7 * gr.size;

        gr.obj[2][1] = new Key();
        gr.obj[2][1].category = "yellow";
        gr.obj[2][1].x = 8 * gr.size;
        gr.obj[2][1].y = 9 * gr.size;
    }
}

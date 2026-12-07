//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package tiles;

import java.awt.Graphics2D;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import javax.imageio.ImageIO;

import Main.GameRunner;

public class TileDrawer 
{
    GameRunner gr;
    public Tiles[] tiles;
    public int map[][][];

    public TileDrawer(GameRunner gr)
    {
        this.gr = gr;
        tiles = new Tiles[20];
        map = new int[gr.maxMapNum][gr.worldCol][gr.worldRow];

        getTile();
        readMapData("game/Sprites/maps/mainMap.txt", 0);
        readMapData("game/Sprites/maps/redHouseMap.txt", 1);
        readMapData("game/Sprites/maps/redHouseUpstairs.txt", 2);
    }

    public void getTile()
    {
        for(int i = 0; i < tiles.length; i++)
        {
            tiles[i] = new Tiles();
        }
        
        try
        {
            tiles[0].image = ImageIO.read(new File("game/Sprites/GroundTextures/Grass.png"));

            //load path textures
            tiles[1].image = ImageIO.read(new File("game/Sprites/Path/Path.png"));

            tiles[2].image = ImageIO.read(new File("game/Sprites/OtherTextures/wood.png"));

            tiles[3].image = ImageIO.read(new File("game/Sprites/OtherTextures/water.png"));
            tiles[3].collision = true;
            
            tiles[4].image = ImageIO.read(new File("game/Sprites/OtherTextures/tree.png"));
            tiles[4].collision = true;

            tiles[5].image = ImageIO.read(new File("game/Sprites/OtherTextures/Stone.png"));
            tiles[5].collision = true;

            tiles[6].image = ImageIO.read(new File("game/Sprites/OtherTextures/StoneShaded.png"));
            tiles[6].collision = true;

            tiles[7].image = ImageIO.read(new File("game/Sprites/OtherTextures/void.png"));
            tiles[7].collision = true;

            tiles[8].image = ImageIO.read(new File("game/Sprites/OtherTextures/gravel.png"));

            tiles[9].image = ImageIO.read(new File("game/Sprites/OtherTextures/wood_stair.png"));
            tiles[9].collision = true;

            tiles[10].image = ImageIO.read(new File("game/Sprites/OtherTextures/wood_stair_flipped.png"));
            tiles[10].collision = true;

            tiles[11].image = ImageIO.read(new File("game/Sprites/OtherTextures/wood.png"));
            tiles[11].collision = true;
        } 
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    public void readMapData(String path, int mapNum)
    {
        File mapData = new File(path);
        int col = 0;
        int row = 0;

        try (Scanner reader = new Scanner(mapData)) 
        {
            while(reader.hasNextInt())
            {
                int tileType = reader.nextInt();

                map[mapNum][col][row] = tileType;

                col++;
                if(col == gr.worldCol)
                {
                    col = 0;
                    row++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void drawTiles(Graphics2D g2d)
    {
        int col = 0;
        int row = 0;

        while(col < gr.worldCol && row < gr.worldRow)
        {
            int tile = map[gr.currentMap][col][row];
            
            int worldX = col * gr.size;
            int worldY = row * gr.size;
            int screenX = worldX - gr.player.x + gr.player.cameraX;
            int screenY = worldY - gr.player.y + gr.player.cameraY;

            g2d.drawImage(tiles[tile].image, screenX, screenY, gr.size, gr.size, null);
            col++;

            if(col == gr.worldCol)
            {
                col = 0;
                row++;
            }
        }
    }
}

//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Main;

import creature.Entity;

public class CheckCollision 
{
    GameRunner gr;
    public CheckCollision(GameRunner gr)
    {
        this.gr = gr;
    }

    public void checkCollisionTile(Entity e)
    {
        int leftX = e.x + e.hitbox.x;
        int rightX = e.x + e.hitbox.x + e.hitbox.width;
        int top = e.y + e.hitbox.y;
        int bottom = e.y + e.hitbox.y + e.hitbox.height;

        int leftCol = leftX/gr.size;
        int rightCol = rightX/gr.size;
        int topRow = top/gr.size;
        int bottomRow = bottom/gr.size;

        int tile1, tile2;

        if(e.direction.equals("up"))
        {
            topRow = (top - e.speed)/gr.size;
            tile1 = gr.td.map[gr.currentMap][leftCol][topRow];
            tile2 = gr.td.map[gr.currentMap][rightCol][topRow];
            if(gr.td.tiles[tile1].collision == true || gr.td.tiles[tile2].collision == true)
            {
                e.collision = true;
            }
        }
        else if(e.direction.equals("down"))
        {
            bottomRow = (bottom + e.speed)/gr.size;
            tile1 = gr.td.map[gr.currentMap][leftCol][bottomRow];
            tile2 = gr.td.map[gr.currentMap][rightCol][bottomRow];
            if(gr.td.tiles[tile1].collision == true || gr.td.tiles[tile2].collision == true)
            {
                e.collision = true;
            }
        }
        else if(e.direction.equals("left"))
        {
            leftCol = (leftX - e.speed)/gr.size;
            tile1 = gr.td.map[gr.currentMap][leftCol][topRow];
            tile2 = gr.td.map[gr.currentMap][leftCol][bottomRow];
            if(gr.td.tiles[tile1].collision == true || gr.td.tiles[tile2].collision == true)
            {
                e.collision = true;
            }
        }
        else if(e.direction.equals("right"))
        {
            rightCol = (rightX + e.speed)/gr.size;
            tile1 = gr.td.map[gr.currentMap][rightCol][topRow];
            tile2 = gr.td.map[gr.currentMap][rightCol][bottomRow];
            if(gr.td.tiles[tile1].collision == true || gr.td.tiles[tile2].collision == true)
            {
                e.collision = true;
            }
        }
    }

    public int checkCollisionObject(Entity e, boolean player)
    {
        int index = 999;

        for(int i = 0; i < gr.obj[1].length; i++)
        {
            if(gr.obj[gr.currentMap][i] != null)
            {
                //get e's hitbox
                e.hitbox.x = e.x + e.hitbox.x;
                e.hitbox.y = e.y + e.hitbox.y;

                //get obj hitbox
                gr.obj[gr.currentMap][i].hitbox.x = gr.obj[gr.currentMap][i].x + gr.obj[gr.currentMap][i].hitbox.x;
                gr.obj[gr.currentMap][i].hitbox.y = gr.obj[gr.currentMap][i].y + gr.obj[gr.currentMap][i].hitbox.y;

                if(e.direction.equals("up"))
                {
                    e.hitbox.y -= e.speed;
                    if(e.hitbox.intersects(gr.obj[gr.currentMap][i].hitbox))
                    {
                        if(gr.obj[gr.currentMap][i].collision == true)
                        {
                            e.collision = true;
                        }
                        if(player == true)
                        {
                            index = i;
                        }
                    }
                }
                else if(e.direction.equals("down"))
                {
                    e.hitbox.y += e.speed;
                    if(e.hitbox.intersects(gr.obj[gr.currentMap][i].hitbox))
                    {
                        if(gr.obj[gr.currentMap][i].collision == true)
                        {
                            e.collision = true;
                        }
                        if(player == true)
                        {
                            index = i;
                        }
                    }
                }
                else if(e.direction.equals("left"))
                {
                    e.hitbox.x -= e.speed;
                    if(e.hitbox.intersects(gr.obj[gr.currentMap][i].hitbox))
                    {
                        if(gr.obj[gr.currentMap][i].collision == true)
                        {
                            e.collision = true;
                        }
                        if(player == true)
                        {
                            index = i;
                        }
                    }
                }
                else if(e.direction.equals("right"))
                {
                    e.hitbox.y += e.speed;
                    if(e.hitbox.intersects(gr.obj[gr.currentMap][i].hitbox))
                    {
                        if(gr.obj[gr.currentMap][i].collision == true)
                        {
                            e.collision = true;
                        }
                        if(player == true)
                        {
                            index = i;
                        }
                    }
                }
                e.hitbox.x = e.hitboxDefaultX;
                e.hitbox.y = e.hitboxDefaultY;
                gr.obj[gr.currentMap][i].hitbox.x = gr.obj[gr.currentMap][i].hitboxDefaultX;
                gr.obj[gr.currentMap][i].hitbox.y = gr.obj[gr.currentMap][i].hitboxDefaultY;
            }
        }

        return index;
    }
}

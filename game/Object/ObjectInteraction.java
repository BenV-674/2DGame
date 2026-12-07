package Object;

import java.awt.Graphics2D;

import Main.GameRunner;
import creature.Player;
import Main.MessageDrawer;

public class ObjectInteraction 
{
    GameRunner gr;
    public boolean redCollected = false;
    public boolean yellowCollected = false;
    MessageDrawer md = new MessageDrawer();
    String message = "";

    public ObjectInteraction(GameRunner gr)
    {
        this.gr = gr;
    }

    public void keyInteraction(String classification, int i)
    {
        if(classification.equals("red"))
        {
            redCollected = true;
            message = "A house up the hill";
        }
        if(classification.equals("yellow"))
        {
            yellowCollected = true;
            message = "A path unlocks";
        }
        gr.obj[gr.currentMap][i] = null;
    }

    public void doorInteraction(String classification, int i)
    {
        if(classification.equals("red")) 
        {
            if(redCollected || gr.obj[gr.currentMap][i].unlocked)
            {
                gr.obj[gr.currentMap][i].image = gr.obj[gr.currentMap][i].imageAlt;
                gr.obj[gr.currentMap][i].collision = false;
                gr.obj[gr.currentMap][i].unlocked = true;
                
                gr.currentMap = 1;

                message = "Abandonded House";
            }
        }
        else if(classification.equals("yellow"))
        {
            if(yellowCollected || gr.obj[gr.currentMap][i].unlocked)
            {
                gr.obj[gr.currentMap][i].image = gr.obj[gr.currentMap][i].imageAlt;
                gr.obj[gr.currentMap][i].collision = false;
                gr.obj[gr.currentMap][i].unlocked = true;
            }
        }
        else
        {
            gr.currentMap = 0;
            message = "";
        }
    }

    public void stairInteraction(String classification, int i, Player p)
    {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        if(classification.equals("red"))
        {
            if(gr.currentMap == 1)
            {
                gr.currentMap = 2;
                p.x -= gr.size;
                p.direction = "left";
            }
            else if(gr.currentMap == 2)
            {
                gr.currentMap = 1;
                p.x -= gr.size;
                p.direction = "left";
            }
        }
    }

    public void drawInteractionMessage(Graphics2D g2d)
    {
        if(!message.equals(""))
            md.drawMessage(g2d, message, 5, gr.height - 10);
    }
}
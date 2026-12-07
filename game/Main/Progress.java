package Main;

import Object.ObjectInteraction;

public class Progress 
{
    GameRunner gr;
    
    public Progress(GameRunner gr)
    {
        this.gr = gr;
    }
    
    public int getProgress(ObjectInteraction oi)
    {
        int progress = 0;

        if(oi.redCollected)
        {
            progress += 25;
        }

        if(gr.obj[0][2].unlocked)
        {
            progress += 25;
        }

        if(oi.yellowCollected)
        {
            progress += 25;
        }

        return progress;
    }
}

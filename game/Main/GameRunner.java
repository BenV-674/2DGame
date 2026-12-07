//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

import Object.GameObject;
import Object.ObjectInteraction;
import creature.Player;
import tiles.TileDrawer;

public class GameRunner extends JPanel implements Runnable
{
    //pixel/size settings
    final int textureSize = 16;
    final int scale = 3;
    public final int size = textureSize * scale;
    
    public final int screenCol = 16;
    public final int screenRow = 12;
    
    public final int width = size * screenCol;
    public final int height = size * screenRow;

    //whole world variables
    public final int worldCol = 50;
    public final int worldRow = 50;
    public final int maxMapNum = 10;
    public int currentMap = 0;

    public final int worldWidth = size * worldCol;
    public final int worldHeight = size * worldRow;

    int FPS = 30;
    
    InputHandler handler = new InputHandler();
    ObjectInteraction oi = new ObjectInteraction(this);
    public Player player = new Player(this, handler, oi);
    TileDrawer td = new TileDrawer(this);
    PauseMenu pm = new PauseMenu(this);
    MessageDrawer md = new MessageDrawer();

    Thread gameThread;

    public CheckCollision cc = new CheckCollision(this);
    public ObjectCreator od = new ObjectCreator(this);
    public GameObject[][] obj = new GameObject[maxMapNum][10]; 

    //creates GameRunner object, makes JPanel to be added to JFrame
    public GameRunner()
    {
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(handler);
        this.setFocusable(true);
    }

    public void gameSetup()
    {
        od.createObject();
    }

    //starts game loop
    public void startGame()
    {
        gameThread = new Thread(this);
        gameThread.start();
    }
    
    //game loop
    @Override
    public void run() {

        double drawPerSecond = 1000000000/FPS;
        double drawNextTime = System.nanoTime() + drawPerSecond;

        while(gameThread != null)
        {
            //update info
            update();
            //draw
            repaint();

            try 
            {
                double timeUntilDraw = drawNextTime - System.nanoTime();
                timeUntilDraw /= 1000000; //converts from nano to milli seconds

                if(timeUntilDraw < 0)
                {
                    timeUntilDraw = 0;
                }

                Thread.sleep((long) timeUntilDraw);

                drawNextTime += drawPerSecond;

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    //updates position of object based on user input
    public void update()
    {
        player.update();
    }

    //repaints screen
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        td.drawTiles(g2d);

        for(int i = 0; i < obj[1].length; i++)
        {
            if(obj[currentMap][i] != null)
            {
                obj[currentMap][i].draw(g2d, this);
            }
        }

        player.draw(g2d);
        md.drawCoordinates(g2d, ((player.x-8)/size + 1) + ", " + ((player.y-8)/size + 1), 677, 37, this);

        if(handler.paused)
        {
            pm.drawPauseMenu(g2d, oi);
        }

        oi.drawInteractionMessage(g2d);

        g2d.dispose();
    }
}
//coded using tutorial by Ryisnow on YouTube
//https://www.youtube.com/@RyiSnow/videos

package Main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputHandler implements KeyListener {

    public boolean pressedUp;
    public boolean pressedDown;
    public boolean pressedLeft;
    public boolean pressedRight;
    public boolean paused;
    public boolean isPressed;

    @Override
    public void keyTyped(KeyEvent e) 
    {
    }

    @Override
    public void keyPressed(KeyEvent e) 
    {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W)
        {
            pressedUp = true;
            isPressed = true;
        }
        if(code == KeyEvent.VK_A)
        {
            pressedLeft = true;
            isPressed = true;
        }
        if(code == KeyEvent.VK_S)
        {
            pressedDown = true;
            isPressed = true;
        }
        if(code == KeyEvent.VK_D)
        {
            pressedRight = true;
            isPressed = true;
        }

        if(code == KeyEvent.VK_ESCAPE)
        {
            paused = !paused;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) 
    {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W)
        {
            pressedUp = false;
            isPressed = false;
        }
        if(code == KeyEvent.VK_A)
        {
            pressedLeft = false;
            isPressed = false;
        }
        if(code == KeyEvent.VK_S)
        {
            pressedDown = false;
            isPressed = false;
        }
        if(code == KeyEvent.VK_D)
        {
            pressedRight = false;
            isPressed = false;
        }
    }
}
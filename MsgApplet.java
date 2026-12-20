//P7 - Applet that displays a message
//Steps: 1) extend Applet 2) write paint() 3) drawString. Run with appletviewer (not in VS Code).
//File: MsgApplet.java
import java.applet.Applet;
import java.awt.Graphics;

/* <applet code="MsgApplet" width="300" height="100"></applet> */
public class MsgApplet extends Applet {
    public void paint(Graphics g) {
        g.drawString("Hello Applet", 50, 50);
    }
}

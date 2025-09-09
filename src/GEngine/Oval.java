package GEngine;

/**
 * Oval defines object that...
 * @author uliel | 02/06/2024
 */

import java.awt.Color;
import java.awt.Graphics;

/**
 * Oval is circle object that can be drawn on Graphics Surface.
 * @author ILAN PERETZ | 29/02/2024
 */
public class Oval
{
    // Attributes תכונות
    private double x, y;        // ball location center point (x,y) 
    private double radius;      // ball radius
    private Color color;        // ball color
    private String text;        // ball text
    private double dx, dy; 
    public double width;       // rect width
    public double height;// ball velocity (direction & speed) for movment 

    // Methoods פעולות
    /**
     * Construct a Ball
     * @param cx coordinate x of ball location (center point)
     * @param cy coordinate y of ball location (center point)
     * @param radius ball radius
     * @param color ball color
     */
    public Oval(int cx, int cy, double radius, Color color)
    {
        this.x = cx;
        this.y = cy;
        this.radius = radius;
        this.color = color;
    }

    public void draw(Graphics g)
    {
        // ציור קוו היקפי כהה
        g.setColor(color);
        g.fillOval((int) (x - radius), (int) (y - radius), 2 * (int)radius, 2 * (int)radius);
    }

    public double getX()
    {
        return x;
    }

    public void setX(double x)
    {
        this.x = x;
    }

    public double getY()
    {
        return y;
    }

    public void setY(double y)
    {
        this.y = y;
    }

    public void setLocation(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(int radius)
    {
        this.radius = radius;
    }

    public Color getColor()
    {
        return color;
    }

    public void setColor(Color color)
    {
        this.color = color;
    }

    public String getText()
    {
        return text;
    }

    public void setText(String text)
    {
        this.text = text;
    }

    public void setDx(double dx)
    {
        this.dx = dx;
    }

    public void setDy(double dy)
    {
        this.dy = dy;
    }

    public double getDx()
    {
        return dx;
    }

    public double getDy()
    {
        return dy;
    }

    public void setVelocity(double dx, double dy)
    {
        setDx(dx);
        setDy(dy);
    }

    public void move(int cw, int ch)
    {
        x += dx;
        y += dy;
        
        if((x-radius)<0 || (x+radius)>cw)
           dx = -dx;
        
        if((y-radius)<0 || (y+radius)>ch)
           dy = -dy;
    }
    
    public void move()
    {
        x += dx;
        y += dy;
    }

    public void moveBy(double tx, double ty)
    {
        x += tx;
        y += ty;
    }

    public boolean isCollideWith(Oval otherOval)
    {
        double deltaX = this.x - otherOval.x;
        double deltaY = this.y - otherOval.y;
        double distance = Math.sqrt(deltaX*deltaX + deltaY*deltaY);
        
        if(distance <= (this.radius + otherOval.radius))
            return true;
        return false;
    }
    
   
    // האם נקודה נמצאת בתוך שטח הכדור
    public boolean isPointInside(int px, int py)
    {
        double deltaX = this.x - px;
        double deltaY = this.y - py;
        double distance = Math.sqrt(deltaX*deltaX + deltaY*deltaY);
        
        if(distance <= radius)
            return true;
        return false;
    }
}


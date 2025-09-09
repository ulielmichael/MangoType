package GEngine;



import java.awt.Color;
import java.awt.Graphics;

/**
 * Rect is...
 * @author ILAN PERETZ | 20/03/2024
 */
public class Rect
{
    // Attributes תכונות
    public double x;
    // Attributes תכונות
    public double y; // rect location top-left corner point (x,y)
    public double width;       // rect width
    public double height;      // rect he
    private Color color;        // rect color
    private double dx, dy;      //
    
    // Methoods פעולות

    public Rect(double x, double y, double width, double height)
    {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        //this.color = Color.RED;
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

    public double getWidth()
    {
        return width;
    }

    public void setWidth(double width)
    {
        this.width = width;
    }

    public double getHeight()
    {
        return height;
    }

    public void setHeight(double height)
    {
        this.height = height;
    }

    public Color getColor()
    {
        return color;
    }

    public void setColor(Color color)
    {
        this.color = color;
    }

    public double getDx()
    {
        return dx;
    }

    public void setDx(double dx)
    {
        this.dx = dx;
    }

    public double getDy()
    {
        return dy;
    }

    public void setDy(double dy)
    {
        this.dy = dy;
    }
    
    public void draw(Graphics g)
    {
        // ציור קוו היקפי כהה
        g.setColor(color);
        g.fillRect((int) x, (int) y, (int)width, (int)height);
    }
    
    public void move(int cw)
    {
        x += dx;
        
        if(x <= 0)
            x=0;
        if(x+width >= cw)
            x = cw-width;
    }
    
    public void move()
    {
        x += dx;
        y += dy;
    }
}

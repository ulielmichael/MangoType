package mangotype;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Random;

public class Word
{
    private String word;
    private String originalWord;
    private double x, y;
    private double speed;
    private double width;
    private double height;
    private Font font;
    private static final int LETTERWIDTH = 20;
    private static final int LETTERHEIGHT = 30;

    private int typedLetters;

    private long lastTypeTime;

    private static final double SCREEN_HEIGHT = 600;
    private Color letterColor;

    public Word(String word, double x, double y, double width, double height, double speed)
    {
        this.word = word;
        this.originalWord = word;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        this.font = new Font("Arial", Font.BOLD, 20);
        this.typedLetters = 0;

        this.lastTypeTime = System.currentTimeMillis();
        this.letterColor = Color.white;
    }

    public void draw(Graphics g)
    {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setFont(font);

        g2d.setColor(Color.white);
        g2d.drawString(word.substring(0, typedLetters), (int) x, (int) y);

        g2d.setColor(letterColor);
        float letterWidth = (float) (width / word.length());
        g2d.drawString(word.substring(typedLetters), (int) (x + typedLetters * letterWidth), (int) y);
    }

    public void typeLetter()
    {
        if (typedLetters < word.length())
        {
            typedLetters++;
        }
    }

    public void removeFirstLetter()
    {
        if (!word.isEmpty())
        {
            word = word.substring(1);
            typedLetters = 0;
            lastTypeTime = System.currentTimeMillis();
        }
    }

    public void removeLetterAt(int index)
    {
        if (index >= 0 && index < word.length())
        {
            word = word.substring(0, index) + word.substring(index + 1);
        }
    }

    public int calculateScore()
    {
        long timeTaken = System.currentTimeMillis() - lastTypeTime;
        int baseScore = 10;
        int speedBonus = (int) Math.max(0, 1000 - timeTaken) / 100;
        return baseScore + speedBonus;
    }

    // Getters and setters
    public String getWord()
    {
        return word;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double getWidth()
    {
        return width;
    }

    public double getHeight()
    {
        return height;
    }

    public double getSpeed()
    {
        return speed;
    }

    public void setSpeed(double speed)
    {
        this.speed = speed;
    }

    public boolean isEmpty()
    {
        return word.isEmpty();
    }

    public boolean reachedBottom()
    {
        return y + height > SCREEN_HEIGHT;
    }

    public int getOriginalLength()
    {
        return originalWord.length();
    }

    public double getLetterX(int index)
    {
        return x + index * LETTERWIDTH;
    }

    public double getLetterY()
    {
        return y + LETTERHEIGHT / 2;
    }

    public void move()
    {
        y += speed;

        if (reachedBottom())
        {

            System.out.println("Word reached bottom: " + word);
        }
    }

    public void typeLetter(char letter)
    {
        if (typedLetters < word.length() && word.charAt(typedLetters) == letter)
        {
            typedLetters++;
            changeLetterColor();
        }
    }

    private void changeLetterColor()
    {

        Random rand = new Random();
        letterColor = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
    }

    public int getTypedLetters()
    {
        return typedLetters;
    }

    public void setTypedLetters(int length)
    {
        if (length >= 0 && length <= word.length())
        {
            this.typedLetters = length;
        } else
        {
            throw new IllegalArgumentException("Invalid number of typed letters");
        }
    }
}

package mangotype;

import GEngine.GEngine;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import mangotype.Word;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import GEngine.Sound;

public class MyGame extends GEngine
{

    private ArrayList<Word> wordList;
    private int score;
    private int level;
    private int lives;
    private long startTime;
    private int elapsedSeconds;
    private GameState currentState;
    private static final int INITIALLIVES = 3;
   
    private boolean isGameOver;
    private Image bg1Image, bg2Image;
    private Sound backgroundMusic;
    private Sound levelUpSound;

    private static final float EASYWORDSPEED = 0.5f;
    private static final float MEDIUMWORDSPEED = 0.7f;
    private static final float HARDWORDSPEED = 1f;

    private static final int EASYWORDSPERLEVEL = 20;
    private static final int MEDIUMWORDSPERLEVEL = 40;
    private static final int HARDWORDSPERLEVEL = 60;
    private ImageIcon gif1;

    public enum GameState
    {
        STARTSCREEN,
        LEVEL1,
        LEVEL2,
        LEVEL3,
        PAUSED,
        GAMEOVER,
        HELPSCREEN,

    }

    public MyGame()
    {
        super(800, 600, "MyGame");
        loadAssets();
        init();
    }

    private void init()
    {
        backgroundMusic.playLoop();
        wordList = new ArrayList<>();
        score = 0;
        level = 1;
        lives = INITIALLIVES;
        isGameOver = false;
        startTime = System.currentTimeMillis();
        elapsedSeconds = 0;
        currentState = GameState.STARTSCREEN;
        
        addNewWord(EASYWORDSPERLEVEL);

        gif1 = new ImageIcon(getClass().getResource("/assets/p.gif"));

    }

    private void handleUserInput()
    {
        for (char c = 'a'; c <= 'z'; c++)
        {
            if (keyboard.keyDownOnce(KeyEvent.getExtendedKeyCodeForChar(c)))
            {
                
                checkLetter(c);
            }
        }

    }

    private void checkLetter(char c)
    {
        Iterator<Word> iterator = wordList.iterator();
        while (iterator.hasNext())
        {
            Word word = iterator.next();
            if (word.getWord().charAt(0) == c)
            {
                word.removeFirstLetter();
                if (word.getWord().isEmpty())
                {
                    iterator.remove();
                    switch (currentState)
                    {
                        case LEVEL1:
                            score += 1;
                            break;
                        case LEVEL2:
                            score += 2;
                            break;
                        case LEVEL3:
                            score += 3;
                            break;
                    }
                    addNewWord(MEDIUMWORDSPEED);
                }
                return;
            }
        }
    }

    private String generateRandomWord()
    {
        String[] easyWords =
        {
            "cat", "dog", "car", "book", "tree", "fish", "bird", "hat", "pen", "cup",
            "sun", "moon", "star", "ball", "cake", "milk", "bed", "shoe", "hand", "foot",
            "eye", "nose", "hair", "girl", "boy", "man", "woman", "baby", "red", "blue",
            "green", "big", "small", "hot", "cold", "old", "new", "good", "bad", "happy",
            "sad", "day", "night", "food", "water", "door", "room", "home", "school", "toy"
        };
        String[] mediumWords =
        {
            "apple", "banana", "chair", "table", "phone", "shirt", "pants", "cloud", "rain", "snow",
            "river", "mountain", "flower", "grass", "rock", "bear", "lion", "elephant", "monkey", "tiger",
            "pencil", "paper", "computer", "keyboard", "mouse", "plate", "fork", "spoon", "knife", "bowl",
            "train", "plane", "boat", "bicycle", "bus", "tall", "short", "round", "square", "thin",
            "thick", "soft", "hard",  "heavy", "morning", "evening", "spring", "summer", "winter",
            "orange", "grape", "strawberry", "lemon", "peach", "couch", "bed", "lamp", "mirror", "clock",
            "hat", "jacket", "skirt", "shoes", "sun", "moon", "star", "wind", "fog", "ocean",
            "lake", "tree", "bush", "leaf", "dog", "cat", "rabbit", "horse", "cow", "book",
            "notebook", "ruler", "eraser", "backpack", "window", "door", "car", "truck", "motorcycle", "helmet",
            "gloves", "scarf", "socks", "blanket", "pillow", "radio", "television", "remote", "camera", "watch",
            "ring", "bracelet", "necklace", "earrings", "cup", "glass", "bottle", "can", "napkin", "towel",
            "soap", "shampoo", "toothbrush", "toothpaste", "shower", "bathtub", "sink", "closet", "drawer", "shelf",
            "painting", "picture", "vase", "frame", "curtain", "carpet", "rug", "chair", "desk", "suitcase",
            "wallet", "purse", "belt", "tie", "cap", "pen", "marker", "chalk", "paintbrush", "palette",
            "glue", "scissors", "tape", "stapler", "envelope", "stamp", "notepad", "calendar", "clock", "alarm"
        };
        String[] hardWords =
        {
            "orange", "grape", "strawberry", "lemon", "peach", "couch", "bed", "lamp", "mirror", "clock",
            "hat", "coat", "skirt", "shoes", "moon", "star", "wind", "fog", "ocean", "lake",
            "bush", "leaf", "dog", "cat", "rabbit", "horse", "cow", "book", "notebook", "ruler",
            "eraser", "bag", "window", "door", "car", "truck", "motorcycle", "helmet", "gloves", "scarf",
            "socks", "blanket", "pillow", "radio", "television", "remote", "camera", "watch", "ring", "bracelet",
            "necklace", "earrings", "mug", "glass", "bottle", "can", "napkin", "towel", "soap", "shampoo",
            "toothbrush", "toothpaste", "shower", "bathtub", "sink", "closet", "drawer", "shelf", "painting", "picture",
            "vase", "frame", "curtain", "carpet", "suitcase", "wallet", "purse", "belt", "tie", "cap",
            "pen", "marker", "chalk", "paintbrush", "palette", "glue", "scissors", "tape", "stapler", "envelope",
            "stamp", "notepad", "calendar", "alarm clock", "compass", "map", "globe", "glasses", "umbrella", "fan",
            "confusing", "complicated", "noise", "harmful", "temporary", "sneaky", "chatty", "control", "beginning", "compare",
            "colorful", "like", "sweet", "bad", "confuse", "observant", "dreamy", "stubborn", "secretive", "repetition",
            "common", "hesitate", "playful", "prejudiced", "connect", "spirit", "old-fashioned", "aggressive", "clear", "thin",
            "avoid", "picky", "friendly", "mixed", "sneaky", "risk", "movement", "talkative", "troublemaker", "naming",
            "showy", "disloyal", "typical", "bitter", "luck", "quiet", "certain", "respected", "longing", "eager",
            "abstruse", "byzantine", "cacophony", "deleterious", "ephemeral", "furtive", "garrulous", "hegemony", "inchoate", "juxtapose",
            "kaleidoscopic", "labyrinthine", "mellifluous", "nefarious", "obfuscate", "perspicacious", "quixotic", "recalcitrant", "surreptitious", "tautology",
            "ubiquitous", "vacillate", "whimsical", "xenophobic", "yoke", "zeitgeist", "anachronistic", "bellicose", "cogent", "diaphanous",
            "equivocate", "fastidious", "gregarious", "heterogeneous", "insidious", "jeopardize", "kinesthetic", "loquacious", "miscreant", "nomenclature",
            "ostentatious", "perfidious", "quintessential", "rancorous", "serendipity", "taciturn", "unequivocal", "venerable", "wistful", "zealous"
        };
        String[] selectedWords;
        switch (currentState)
        {
            case LEVEL1:
                selectedWords = easyWords;
                break;
            case LEVEL2:
                selectedWords = mediumWords;
                break;
            case LEVEL3:
                selectedWords = hardWords;
                break;
            default:
                selectedWords = easyWords;
        }

        return selectedWords[new Random().nextInt(selectedWords.length)];
    }

    private void startLevel1()
    {
        wordList.clear();
        level = 1;
        addNewWord(EASYWORDSPEED);
    }

    private void startLevel2()
    {
        wordList.clear();
        level = 2;

        for (int i = 0; i < 2; i++)
        {
            addNewWord(MEDIUMWORDSPEED);
        }
    }

    private void startLevel3()
    {
        wordList.clear();
        level = 3;
        currentState = GameState.LEVEL3;

        for (int i = 0; i < 3; i++)
        {
            addNewWord(HARDWORDSPEED);
        }
    }

private void addNewWord(float speed) {
    String wordString = generateRandomWord();
    double wordWidth = wordString.length() * 20; 
    double x = Math.random() * (getCanvasWidth() - wordWidth);
    
   
    boolean overlap;
    do {
        overlap = false;
        for (Word existingWord : wordList) {
            if (Math.abs(x - existingWord.getX()) < wordWidth) {
                overlap = true;
                x = Math.random() * (getCanvasWidth() - wordWidth);
                break;
            }
        }
    } while (overlap);

    Word newWord = new Word(wordString, x, 0, wordWidth, 30, speed);
    wordList.add(newWord);
}
    private void addNewWord()
    {
        int wordsToAdd;
        float speed;

        switch (currentState)
        {
            case LEVEL1:
                wordsToAdd = 1;
                speed = EASYWORDSPEED;
                break;
            case LEVEL2:
                wordsToAdd = 2;
                speed = MEDIUMWORDSPEED;
                break;
            case LEVEL3:
                wordsToAdd = 3;
                speed = HARDWORDSPEED;
                break;
            default:
                wordsToAdd = 1;
                speed = EASYWORDSPEED;
        }

        for (int i = 0; i < wordsToAdd; i++)
        {
            if (wordList.size() < getMaxWordsOnScreen())
            {
                String wordString = generateRandomWord();
                double x = Math.random() * (getCanvasWidth() - 100);
                Word newWord = new Word(wordString, x, 0, 100, 30, speed);
                wordList.add(newWord);
            }
        }
    }

    private int getMaxWordsOnScreen()
    {
        switch (currentState)
        {
            case LEVEL1:
                return 1;
            case LEVEL2:
                return 2;
            case LEVEL3:
                return 3;
            default:
                return 1;
        }
    }

    private int getWordsPerLevel()
    {
        switch (currentState)
        {
            case LEVEL1:
                return EASYWORDSPERLEVEL;
            case LEVEL2:
                return MEDIUMWORDSPERLEVEL;
            case LEVEL3:
                return HARDWORDSPERLEVEL;
            default:
                return EASYWORDSPERLEVEL;
        }
    }

    @Override
    public void update()
    {
        if (keyboard.keyDownOnce(KeyEvent.VK_F1))
        {
            currentState = GameState.HELPSCREEN;
            return;
        }

        switch (currentState)
        {
            case STARTSCREEN:
                updateStartScreen();
                break;
            case LEVEL1:
            case LEVEL2:
            case LEVEL3:
                updateGameplay();
                break;
            case PAUSED:
                updatePaused();
                break;
            case GAMEOVER:
                updateGameOver();
                break;
            case HELPSCREEN:
                updateHelpScreen();
                break;

        }
    }

    private void updateStartScreen()
    {
        if (keyboard.keyDownOnce(KeyEvent.VK_ENTER))
        {
            currentState = GameState.LEVEL1;
            startLevel1();
        }
    }

    private void updateGameplay()
    {
        if (keyboard.keyDownOnce(KeyEvent.VK_F2))
        {
            currentState = GameState.PAUSED;
            return;
        }

        ArrayList<Word> wordsToRemove = new ArrayList<>();
        for (Word word : wordList)
        {
            word.move();
            if (word.getY() > getCanvasHeight())
            {
                wordsToRemove.add(word);
                lives--;
                if (lives <= 0)
                {
                    currentState = GameState.GAMEOVER;
                    return;
                }
            }
        }
        wordList.removeAll(wordsToRemove);

        if (wordList.isEmpty() || (score > 0 && score % getWordsPerLevel() == 0))
        {
            addNewWord();
        }

        if (score < EASYWORDSPERLEVEL)
        {
            if (currentState != GameState.LEVEL1)
            {
                currentState = GameState.LEVEL1;
                startLevel1();
            }
        } else if (score < EASYWORDSPERLEVEL + MEDIUMWORDSPERLEVEL)
        {
            if (currentState != GameState.LEVEL2)
            {
                currentState = GameState.LEVEL2;
                startLevel2();
                levelUpSound.play();
            }
        } else
        {
            if (currentState != GameState.LEVEL3)
            {
                currentState = GameState.LEVEL3;
                startLevel3();
                levelUpSound.play();
            }
        }

        for (Word word : wordList)
        {
            if (word.getTypedLetters() > word.getWord().length())
            {
                word.setTypedLetters(word.getWord().length());
            }
        }
        
        handleUserInput();

        long currentTime = System.currentTimeMillis();
        elapsedSeconds = (int) ((currentTime - startTime) / 1000);
    }

    private void updatePaused()
    {
        if (keyboard.keyDownOnce(KeyEvent.VK_F2))
        {
            currentState = (level == 1) ? GameState.LEVEL1
                    : (level == 2) ? GameState.LEVEL2 : GameState.LEVEL3;
        }
    }

    private void updateGameOver()
    {
        if (keyboard.keyDownOnce(KeyEvent.VK_ENTER))
        {
            backgroundMusic.stop();
            init();
        }
    }

    private void updateHelpScreen()
    {
        if (keyboard.keyDownOnce(KeyEvent.VK_ESCAPE))
        {
            currentState = (level == 1) ? GameState.LEVEL1
                    : (level == 2) ? GameState.LEVEL2 : GameState.LEVEL3;
        }

    }

    private void loadAssets()
    {
        try
        {
            bg1Image = ImageIO.read(getClass().getResource("/assets/p.gif"));
            bg2Image = ImageIO.read(getClass().getResource("/assets/heart.png"));
            gif1 = new ImageIcon(getClass().getResource("/assets/p.gif"));
            levelUpSound = new Sound("/assets/levelup.wav");
            backgroundMusic = new Sound("/assets/back.wav");

        } catch (IOException ex)
        {
            System.out.println("Error loading image!");
            ex.printStackTrace();
            System.exit(0);
        }
    }

    @Override
    public void draw(Graphics g)
    {
        g.drawImage(bg1Image, 0, 0, null);

        switch (currentState)
        {
            case STARTSCREEN:
                drawStartScreen(g);
                break;
            case LEVEL1:
            case LEVEL2:
            case LEVEL3:
                drawGameplay(g);
                break;
            case PAUSED:
                drawGameplay(g);
                drawPaused(g);
                break;
            case GAMEOVER:
                drawGameOver(g);
                break;
            case HELPSCREEN:
                drawHelpScreen(g);
                break;
        }
    }

    private void drawHelpScreen(Graphics g)
    {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, getCanvasWidth(), getCanvasHeight());

        g.setColor(Color.green);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Help", getCanvasWidth() / 2 - 40, 50);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        String[] helpText =
        {
            "Game Controls:",
            "F1 - Show/Hide Help",
            "F2 - Pause/Resume Game",
            "ENTER - Start Game / Restart (Game Over)",
            "A-Z - Type letters",
            "ESC - Exit Help Screen",
            "Game Rules:",
            "- Type the falling words before they reach the bottom",
            "- Lose a life when a word reaches the bottom",
            "- Game ends when all lives are lost"
        };

        for (int i = 0; i < helpText.length; i++)
        {
            g.drawString(helpText[i], 50, 100 + i * 30);
        }
    }

    private void drawStartScreen(Graphics g)
    {
        g.drawImage(gif1.getImage(), getCanvasWidth() / 50 - 10, getCanvasHeight() / 30 - 100, null);

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.ITALIC, 40));
        g.drawString("Welcome To", getCanvasWidth() / 2 - 120, getCanvasHeight() / 2 - 50);
        g.drawString("Mango Type", getCanvasWidth() / 2 - 130, getCanvasHeight() / 2);

        g.setFont(new Font("Arial", Font.BOLD, 20));

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 18));
        g.drawString("Press ENTER to start the game", getCanvasWidth() / 2 - 120, getCanvasHeight() / 2 + 100);
        g.drawString("Press F1 for Help", getCanvasWidth() / 2 - 70, getCanvasHeight() / 2 + 130);
        g.setColor(Color.orange);

        g.drawString("Created by: Uliel Michael", getCanvasWidth() / 2 - 70, getCanvasHeight() / 2 + 280);
    }

    private void drawGameplay(Graphics g)
    {
        for (Word word : wordList)
        {
            word.draw(g);
        }

        g.setColor(Color.orange);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Level: " + level, 10, 60);
        g.drawString("Time: " + elapsedSeconds + "s", 10, 90);

        for (int i = 0; i < lives; i++)
        {
            g.drawImage(bg2Image, getCanvasWidth() - 40 * (i + 1), 20, null);
        }

        if (currentState == GameState.LEVEL2 || currentState == GameState.LEVEL3)
        {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));

        }
    }

    private void drawPaused(Graphics g)
    {
        g.setColor(new Color(0, 0, 0, 128));
        g.fillRect(0, 0, getCanvasWidth(), getCanvasHeight());
        g.setColor(Color.pink);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("PAUSED", getCanvasWidth() / 2 - 70, getCanvasHeight() / 2);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Press F2 to resume", getCanvasWidth() / 2 - 80, getCanvasHeight() / 2 + 40);
    }

    private void drawGameOver(Graphics g)
    {
        g.setColor(Color.pink);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("GAME OVER", getCanvasWidth() / 2 - 100, getCanvasHeight() / 2);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Press ENTER to play again", getCanvasWidth() / 2 - 100, getCanvasHeight() / 2 + 40);
    }

    public static void main(String[] args)
    {
        MyGame mygame = new MyGame();
        mygame.setVisible(true);
        mygame.start();
        System.out.println("MyGame started!");
    }
}
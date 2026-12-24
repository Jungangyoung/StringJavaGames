package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;

//import org.w3c.dom.Text;

import object.OBJ_Key;

public class UI {

    GamePanel gp;
    Graphics2D g2;
    Font myFont;
    BufferedImage keyImage;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialogue = "";
    public int commandNum = 0;
    public int titleScreenState = 0;
    Color myGreen = new Color(60, 130, 90);
    //0:First Screen 1: Second Screen

    double playTime = 0;
    DecimalFormat dFormat = new DecimalFormat("#0.0");
    
    public UI(GamePanel gp) {
        this.gp = gp;
        //garamond_30B = new Font("Garamond", Font.BOLD, 30);
        //garamond_80B = new Font("Garamond", Font.BOLD, 80);
        
        try {
            InputStream is = getClass().getResourceAsStream("/resources/font/monogram-extended-italic.ttf");
            myFont = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        OBJ_Key key = new OBJ_Key(gp);
        keyImage = key.image;
    }

    public void showMessage(String text) {
        message = text;
        messageOn = true;
    }
    public void draw(Graphics2D g2) {
        this.g2 = g2;
        g2.setFont(myFont);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Color.yellow);

        // TITLE STATE
        if(gp.gameState == gp.titleState) {
            drawTitleScreen();
        }

        // PLAY STATE
        if(gp.gameState == gp.playState) {

        }
        // PAUSE STATE
        if(gp.gameState == gp.pauseState) {
            drawPauseScreen();
        }
        // DIALOGUE STATE
        if(gp.gameState == gp.dialogueState) {
            drawDialogueScreen();
        }
        if(gameFinished == true) {

            g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 50F));
            g2.setColor(Color.orange);

            String text;
            int textLength;
            int x;
            int y;

            text = "You found the treasure!";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();

            x = gp.screenWidth/2 - textLength/2;
            y = gp.screenHeight/2 - (gp.tileSize*2);
            g2.drawString(text, x, y);

            text = "Your Playtime is "+dFormat.format(playTime)+"Min, great!";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();

            x = gp.screenWidth/2 - textLength/2;
            y = gp.screenHeight/2 - gp.tileSize;
            g2.drawString(text, x, y);

            g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 50F));
            g2.setColor(Color.orange);

            text = "Congradulations!";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();

            x = gp.screenWidth/2 - textLength/2;
            y = gp.screenHeight/2 + (gp.tileSize*2);
            g2.drawString(text, x, y);

            gp.gameThread = null;
        }else {
            g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 50F));
            g2.setColor(Color.yellow);
            /* 
            g2.drawImage(keyImage, gp.tileSize/gp.scale/16, gp.tileSize/gp.scale, gp.tileSize/2, gp.tileSize/2, null);
            g2.drawString("x "+ gp.player.hasKey, gp.tileSize/2, gp.tileSize*2/3);
            */
            g2.drawString("FPS = "+ gp.liveFPS, gp.tileSize*50/8, gp.tileSize*21/4);
            
        
            //TIME
            playTime += ((double)1/gp.FPS)/60;
            g2.drawString("Time:"+ dFormat.format(playTime) + "Min", gp.tileSize*200/35, gp.tileSize*23/4);
            
            // MESSAGE
            if(messageOn == true) {
                g2.setFont(g2.getFont().deriveFont(25));
                g2.drawString(message, gp.tileSize/gp.scale, gp.tileSize*gp.maxScreenCol*2/3);
                ++messageCounter;
                if(messageCounter > 180) {
                    messageCounter = 0;
                    messageOn = false;
                }
            }
        }                 
    }

    public void drawTitleScreen() {
        if(titleScreenState == 0) {
            g2.setColor(myGreen);
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

            // TITLE NAME
            g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 90F));
            String text = "String Butter";
            int x = getXforCenteredText(text);
            int y = gp.screenHeight/2 - gp.tileSize*3/2;
            g2.setColor(Color.DARK_GRAY);
            g2.drawString(text, x+gp.tileSize/20, y+gp.tileSize/20);
            g2.setColor(Color.WHITE);
            g2.drawString(text, x, y);
            //player image display
            x = gp.screenWidth/2 - gp.tileSize*3/4;
            y += gp.tileSize/3;
            g2.drawImage(gp.player.left2, x, y, gp.tileSize*3/2, gp.tileSize*3/2, null);
            //menu
            g2.setFont(g2.getFont().deriveFont(Font.PLAIN,55F));
            
            text = "NEW GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize*2;
            g2.drawString(text, x, y);
            if (commandNum == 0) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }

            text = "LOAD GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize/2;
            g2.drawString(text, x, y);
            if (commandNum == 1) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }

            text = "QUIT GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize/2;
            g2.drawString(text, x, y); 
            if (commandNum == 2) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }
        }
        else if(titleScreenState == 1) {
            g2.setColor(myGreen);
            g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
            g2.setFont(g2.getFont().deriveFont(50F));
            g2.setColor(Color.WHITE);

            String text = "Select your Character!";
            int x = getXforCenteredText(text);
            int y = gp.screenHeight/2-gp.tileSize*2;
            g2.drawString(text, x, y);

            text = "Icara";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if (commandNum == 0) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }

            text = "Sonia";
            x = getXforCenteredText(text);
            y += gp.tileSize/2;
            g2.drawString(text, x, y);
            if (commandNum == 1) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }

            text = "Catherine";
            x = getXforCenteredText(text);
            y += gp.tileSize/2;
            g2.drawString(text, x, y);
            if (commandNum == 2) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }

            text = "BACK";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if (commandNum == 3) {
                g2.drawImage(gp.player.right1, x-gp.tileSize, y-gp.tileSize*2/3, gp.tileSize, gp.tileSize, null);
            }


        }     
    }

    public void drawPauseScreen() {
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 80F));
        g2.setColor(Color.ORANGE);
        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight/2;
        g2.drawString(text, x, y);
    }

    public void drawDialogueScreen() {

        // DIALOGUE WINDOW
        int x = gp.tileSize;
        int y = gp.tileSize/4;
        int width = gp.screenWidth - gp.tileSize*2;
        int height = gp.tileSize*2;
        drawSubWindow(x, y, width, height);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 40F));
        x += gp.tileSize/4;
        y += gp.tileSize/2;
        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
        
    }

    public void drawSubWindow(int x, int y, int width, int height) {
        Color c = new Color(0,0,0,180);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 35);

        c = new Color(255,255,255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
    }

    public int getXforCenteredText(String text) {
        int textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - textLength/2;
        return x;
    }
}

package entity;

//import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity{

    GamePanel gp;
    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public int hasKey = 0;
    int standCounter = 0;
    boolean moving = false;
    int pixelCounter = 0;

    public Player (GamePanel gp, KeyHandler keyH) {

        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle();
        solidArea.x = 1;//36
        solidArea.y = 1;//36
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = gp.tileSize - solidArea.x*2;//24
        solidArea.height = gp.tileSize - solidArea.y*2;//24
        
        setDefaultValues();
        getPlayerImage();

    }

    public void setDefaultValues() {
        worldX = gp.tileSize * 20;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "up";
    }
    public void getPlayerImage() {
        try {

            up1 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_up1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_up2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_down1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_down2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_left1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_left2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_right1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/resources/img/player/arrow_right2.png"));

        }catch(IOException e) {
            e.printStackTrace();
        }


    }


    public void update() {

        if(moving == false) {
            if (keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true) {    
                if(keyH.upPressed == true) {
                    direction = "up";
                }
                if(keyH.downPressed == true) {
                    direction = "down";
                }
                if(keyH.leftPressed == true) {
                    direction = "left";
                }
                if(keyH.rightPressed == true) {
                    direction = "right";
                }
                moving = true;
                // CHECK TILE COLLISION
                collisionOn = false;
                gp.cChecker.checkTile(this);

                // CHECK OBJECT COLLISION
                int objIndex = gp.cChecker.checkObject(this, true);
                pickUpObject(objIndex);
            }
            else{
                ++standCounter;
                if(standCounter == 10) {
                    spriteNum = 2;
                    standCounter = 0;
                }
            }
        }
        if (moving == true) {
                // IF COLLISION IS FALSE, PLAYER CAN MOVE, (BOADER CHECKING FIXED)
                if(collisionOn == false) {
                    switch (direction) {
                    case "up":
                        if(worldY >0) {
                            worldY -= speed;                        
                        }
                        break;                
                    case "down":
                        if(worldY < gp.WorldHeight){
                            worldY += speed;
                        }
                        break;
                    case "left":
                        if(worldX >0) {
                            worldX -= speed;
                        }
                        break;
                    case "right":
                        if(worldX < gp.WorldWidth){
                            worldX += speed;
                        }
                        break;            
                    }
                }
                spriteCounter++;
                if(spriteCounter > 8) {
                    if(spriteNum == 1) {
                        spriteNum = 2;
                    }
                    else if(spriteNum == 2) {
                        spriteNum = 1;
                    }
                    spriteCounter = 0;
                } 
                pixelCounter += speed;

                if (pixelCounter == gp.tileSize) {//must can be divided into 5
                    moving = false;
                    pixelCounter = 0;
                }
            }            
    }

    public void pickUpObject(int i) {
        if(i != -1) {
            //gp.obj[i] = null;
            String objectName = gp.obj[i].name;
            switch (objectName) {
                case "Key":
                    gp.playSE(0);
                    ++hasKey;
                    gp.obj[i] = null;
                    //System.out.println("hasKey:"+hasKey);
                    gp.ui.showMessage("You got a key!");
                    break;
                case "Door":
                    if(hasKey > 0) {
                        gp.playSE(0);
                        gp.obj[i] = null;
                        --hasKey;
                        gp.ui.showMessage("You opened a door, yeah!");
                    }
                    else{
                        gp.ui.showMessage("Find a key my dear knight!");
                    }
                    //System.out.println("hasKey:"+hasKey);
                    break;
                case "Crystal":
                    gp.playSE(0);
                    speed += 2;
                    gp.obj[i] = null;
                    gp.ui.showMessage("You got speeded up!");
                    break;
                case "Chest":
                    gp.ui.gameFinished = true;
                    gp.stopMusic();
                    gp.playSE(0);
                    break;
            }
        }
    }

    public void draw(Graphics2D g2) {
        //g2.setColor(Color.white);
        //g2.fillRect(x, y, gp.tileSize, gp.tileSize);
        
        BufferedImage image = null;

        switch (direction) {
            case "up":
                if(spriteNum == 1) {
                image = up1;
                }
                if(spriteNum == 2) {
                image = up2;
                }
                break;
            case "down":
                if(spriteNum == 1) {
                image = down1;    
                }   
                if(spriteNum == 2) {
                image = down2;    
                }       
                break;
            case "left":
                if(spriteNum == 1) {
                image = left1; 
                } 
                if(spriteNum == 2) {
                image = left2; 
                }            
                break;
            case "right":
                if(spriteNum == 1) {
                image = right1;
                } 
                if(spriteNum == 2) {
                image = right2;
                }           
                break;
        }
        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);

        //g2.setColor(Color.yellow); //draw the collisionShape
        //g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
    }
}

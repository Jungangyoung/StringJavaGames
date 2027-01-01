package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import main.GamePanel;
import main.KeyHandler;


public class Player extends Entity{

    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public int hasKey = 0;

    public Player (GamePanel gp, KeyHandler keyH) {
        super(gp);
        
        this.keyH = keyH;

        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        setDefaultValues();
        getPlayerImage();

    }

    public void setDefaultValues() {
        worldX = gp.tileSize * 20;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "up";
        maxLife = 6;
        life = maxLife;
    }
    public void getPlayerImage() {
        
        up1 = setup("/player/arrow_up1");
        up2 = setup("/player/arrow_up2");
        down1 = setup("/player/arrow_down1");
        down2 = setup("/player/arrow_down2");
        left1 = setup("/player/arrow_left1");
        left2 = setup("/player/arrow_left2");
        right1 = setup("/player/arrow_right1");
        right2 = setup("/player/arrow_right2");

    }

    
    
public void update() {// alining with the tilebased movement! TODOTODO

    if(!moving) {

        if(keyH.upPressed || keyH.downPressed ||
           keyH.leftPressed || keyH.rightPressed) {

            if(keyH.upPressed) {
                direction = "up";
            }
            else if(keyH.downPressed) {
                direction = "down";
            }
            else if(keyH.leftPressed) {
                direction = "left";
            }
            else if(keyH.rightPressed) {
                direction = "right";
            }

            moving = true;
        }
        else {
            standCounter++;

            if(standCounter == 10) {
                spriteNum = 2;
                standCounter = 0;
            }
        }
    }

    if(moving) {

        // CHECK COLLISION EVERY UPDATE

        collisionOn = false;

        gp.cChecker.checkTile(this);

        int objIndex = gp.cChecker.checkObject(this, true);
        interactObject(objIndex);
        

        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);    
        interactNPC(npcIndex);
        
        // CHECK MONSTER COLLISION
        int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
        interactMonster(monsterIndex);
        
        // CHECK EVENT
        gp.eHandler.checkEvent();
        gp.keyH.spacepressed = false;
        // MOVEMENT
        if (!collisionOn) {

            switch (direction) {

                case "up":
                    if (worldY >= 0)
                        worldY -= speed;
                    else
                        moving = false;
                    break;

                case "down":
                    if (worldY + speed + gp.tileSize < gp.WorldHeight)
                        worldY += speed;
                    else
                        moving = false;
                    break;

                case "left":
                    if (worldX>= 0)
                        worldX -= speed;
                    else
                        moving = false;
                    break;

                case "right":
                    if (worldX + speed + gp.tileSize < gp.WorldWidth)
                        worldX += speed;
                    else
                        moving = false;
                    break;
            }

            if (moving) {
                spriteCounter++;

                if (spriteCounter > 8) {
                    spriteNum = (spriteNum == 1) ? 2 : 1;
                    spriteCounter = 0;
                }

                pixelCounter += speed;

                if (pixelCounter >= gp.tileSize/2) {
                    moving = false;
                    pixelCounter = 0;
                }
            }

        } else {
            moving = false;
            pixelCounter = 0;
        }
    }
    // invincible Counter no matter player moving or not!
    if(invincible) {
        ++invicibleCounter;
        if(invicibleCounter >= 60) {
            invincible = false;
            invicibleCounter = 0;
        }
    }
}


    public void interactObject(int i) {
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

    public void interactNPC(int i) {
        if(i != -1) {
            //System.out.println("You bumped into an NPC!");
            if(gp.keyH.spacepressed == true) {
                gp.gameState = gp.dialogueState;
                gp.npc[i].speak();
            }
        }   
    }

    public void interactMonster(int i) {
        if(i != -1) {
            if(!invincible) {
                life -= 1;
                invincible = true;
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

        if(invincible) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
        }
        g2.drawImage(image, screenX, screenY, null);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));// Reset Alpha
        //g2.setColor(Color.yellow); //draw the collisionShape
        //g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);

        // DEBUG
        if(gp.keyH.checkDrawTime) {
            g2.setFont(new Font("Arial", Font.PLAIN, 26));
            g2.setColor(Color.CYAN);
            g2.drawString("invincible:"+invicibleCounter, 10, 200);
        }
    }
}

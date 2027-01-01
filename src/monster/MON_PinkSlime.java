package monster;

import java.util.Random;

import entity.Entity;
import main.GamePanel;

public class MON_PinkSlime extends Entity {

    public MON_PinkSlime(GamePanel gp) {
        super(gp);
        type = 2;
        name = "Pink Slime";
        speed = 1;
        maxLife = 4;
        life = maxLife;

        solidArea.x = 1;
        solidArea.y = 1;
        solidArea.width = gp.tileSize - solidArea.x*2;
        solidArea.height = gp.tileSize - solidArea.y*2;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
    }
    public void getImage() {
        up1 = setup("/monster/pinkSlime_up1");
        up2 = setup("/monster/pinkSlime_up2");
        down1 = up1;
        down2 = up2;
        left1 = up1;
        left2 = up2;
        right1 = up1;
        right2 = up2;
    }
    public void setAction(){
        ++actionLockCounter;
        if(actionLockCounter >= 120) {
            Random random = new Random();
            int i = random.nextInt(100)+1;// pick up a number from 1 to 100
            if(i <= 25) {
                direction = "up";
            }
            if(i > 25 && i <= 50) {
                direction = "down";
            }
            if(i > 50 && i <= 75) {
                direction = "left";
            }
            if(i > 75 && i <= 100) {
                direction = "right";
            }
            actionLockCounter = 0;
            moving = true;             
        }       
    }
}

//TODO: monster and npcs idle frame!
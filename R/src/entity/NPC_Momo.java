package entity;

import main.GamePanel;


public class NPC_Momo extends Entity{

    public NPC_Momo(GamePanel gp) {
        super(gp);

        direction = "up";
        speed = 2;

        getImage();
    }
    public void getImage() {
        
        up1 = setup("/npc/momo_up1");
        up2 = setup("/npc/momo_up2");
        down1 = setup("/npc/momo_down1");
        down2 = setup("/npc/momo_down2");
        left1 = setup("/npc/momo_left1");
        left2 = setup("/npc/momo_left2");
        right1 = setup("/npc/momo_right1");
        right2 = setup("/npc/momo_right2");

    }

}

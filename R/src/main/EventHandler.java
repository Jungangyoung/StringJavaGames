package main;

import java.awt.Rectangle;

public class EventHandler {
    GamePanel gp;
    Rectangle eventRect;
    int eventRectDefaultX, eventRectDefaultY;
    //EventRect eventRect[][];

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        //eventRect = new EventRect[gp.maxWorldCol][gp.maxScreenRow];

        //int col = 0;
        //int row = 0;

        eventRect = new Rectangle();
        eventRect.x = 1;
        eventRect.y = 1;
        eventRect.width = gp.tileSize - eventRect.x*2;
        eventRect.height = gp.tileSize - eventRect.y*2;
        eventRectDefaultX = eventRect.x;
        eventRectDefaultY = eventRect.y;
    }

    public void checkEvent() {
        if(hit(22,21, "any") == true) {
            // event happens
            gp.player.moving = false;
            damagePit(gp.dialogueState);
            gp.player.worldX = gp.tileSize * 20;//init position
            gp.player.worldY = gp.tileSize * 21;
        }

        if(hit(22, 23, "any") == true) {
            if(gp.keyH.spacepressed == true) {
                gp.player.moving = false;
                healingPool(gp.dialogueState); 
                gp.player.worldX = gp.tileSize * 20;
                gp.player.worldY = gp.tileSize * 21;
            }
        }

        if(hit(22,25, "any") == true) {
            // event happens
            gp.player.moving = false;
            teleport(gp.dialogueState);
        }
    }

    public boolean hit(int eventCol, int eventRow, String reqDirection) {

        boolean hit = false;

        gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
        eventRect.x = eventCol*gp.tileSize + eventRect.x;
        eventRect.y = eventRow*gp.tileSize + eventRect.y;

        if(gp.player.solidArea.intersects(eventRect)) {
            if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                hit = true;
            }
        }

        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;
        eventRect.x = eventRectDefaultX;
        eventRect.y = eventRectDefaultY;

        return hit;
    }

    public void teleport(int gameState) {
        gp.gameState = gameState;
        gp.ui.currentDialogue = "You magically get teleported";
        gp.player.worldX = gp.tileSize * 1;
        gp.player.worldY = gp.tileSize * 1;
    }

    public void damagePit(int gameState) {
        gp.gameState = gameState;
        gp.ui.currentDialogue = "You get into a visible pit?";
        gp.player.life -= 1;
    }

    public void healingPool(int gameState) {

        //if(gp.keyH.spacepressed == true) {
            gp.gameState = gameState;
            gp.ui.currentDialogue = "You get healed";
            gp.player.life += 1;
        //}
        
    }
}

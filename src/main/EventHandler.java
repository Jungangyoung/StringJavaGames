package main;

public class EventHandler {
    GamePanel gp;   
    EventRect eventRect[][];

    int previousEventX, previousEventY;//to recover the latest position of the player.
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        eventRect = new EventRect[gp.maxWorldCol][gp.maxWorldRow];

        int col = 0;
        int row = 0;
        while(col < gp.maxWorldCol && row < gp.maxWorldRow) {
            eventRect[col][row]= new EventRect();
            eventRect[col][row].x = 1;
            eventRect[col][row].y = 1;
            eventRect[col][row].width = gp.tileSize - eventRect[col][row].x*2;
            eventRect[col][row].height = gp.tileSize - eventRect[col][row].y*2;
            eventRect[col][row].eventRectDefaultX = eventRect[col][row].x;
            eventRect[col][row].eventRectDefaultY = eventRect[col][row].y;
            ++col;
            if(col==gp.maxWorldCol) {
                col = 0;
                ++row;
            }
        }

    }

    public void checkEvent() {

        // Check the player character is more than tile away from the last event.
        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);
        if(distance > gp.tileSize) {
            canTouchEvent = true;
        }
        if(canTouchEvent == true) {
            if(hit(22,21, "any") == true) {
                gp.player.moving = false;
                damagePit(22, 21, gp.dialogueState);
                
            }

            if(hit(22, 23, "any") == true) {
                if(gp.keyH.spacepressed == true) {
                    gp.player.moving = false;
                    healingPool(22, 23, gp.dialogueState); 
                    
                }
            }

            if(hit(22,25, "any") == true) {
                gp.player.moving = false;
                teleport(22, 25, gp.dialogueState);
            }
        }
        
    }

    public boolean hit(int col, int row, String reqDirection) {

        boolean hit = false;

        gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
        eventRect[col][row].x = col*gp.tileSize + eventRect[col][row].x;
        eventRect[col][row].y = row*gp.tileSize + eventRect[col][row].y;

        if(gp.player.solidArea.intersects(eventRect[col][row]) && eventRect[col][row].eventDone == false) {
            if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                hit = true;
                //reset collision position to normal.
                previousEventX = gp.player.worldX;
                previousEventY = gp.player.worldY;
            }
        }

        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;
        eventRect[col][row].x = eventRect[col][row].eventRectDefaultX;
        eventRect[col][row].y = eventRect[col][row].eventRectDefaultY;

        return hit;
    }

    public void teleport(int col, int row, int gameState) {
        gp.gameState = gameState;
        gp.ui.currentDialogue = "You magically get teleported";
        gp.player.worldX = gp.tileSize * 1;
        gp.player.worldY = gp.tileSize * 1;
        eventRect[col][row].eventDone = true;
        canTouchEvent = false;
    }

    public void damagePit(int col, int row, int gameState) {
        gp.gameState = gameState;
        gp.ui.currentDialogue = "You get into a visible pit?";
        gp.player.life -= 1;
        eventRect[col][row].eventDone = true;//once or more than once
        canTouchEvent = false;//moving will not trigger the event again
    }

    public void healingPool(int col, int row, int gameState) {

        //if(gp.keyH.spacepressed == true) {
            gp.gameState = gameState;
            gp.ui.currentDialogue = "You get healed";
            gp.player.life += 1;
            eventRect[col][row].eventDone = true;
            canTouchEvent = false;
        //}
        
    }
}
